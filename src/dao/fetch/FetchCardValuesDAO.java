package dao.fetch;

import utility.database.ConnectionDB;
import data.model.Officer;
import utility.helper.Helper;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import data.model.Complaint;
import data.model.Evidence;
import data.model.Statement;
import data.model.Station;
import data.model.Suspect;
import data.session.GlobalSession;

public class FetchCardValuesDAO extends ConnectionDB {

    // filter officer cards
    public static List<Officer> getFilteredOfficers() {
        List<Officer> officerList = new ArrayList<>();

        String baseQuery = "SELECT o.officer_id, o.person_id, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ' , p.last_name) AS full_name, p.photo, o.rank_name, o.station_id, CONCAT(s.station_name, ' - ', s.district) AS station_name, DATE_FORMAT(o.date_of_joining, '%d-%m-%Y') AS date_of_joining, o.badge_number, o.is_on_duty, o.status FROM officer_details o JOIN personal_details p ON o.person_id = p.person_id JOIN station_details s ON o.station_id = s.station_id";

        String searchCondition = "";
        if (GlobalSession.searchQuery != null && !GlobalSession.searchQuery.isBlank()) {
            String search = GlobalSession.searchQuery.trim();
            searchCondition = " WHERE (p.first_name LIKE '%" + search + "%' OR p.middle_name LIKE '%" + search + "%' OR p.last_name LIKE '%" + search + "%' OR o.badge_number LIKE '%" + search + "%')";
        }

        String sortCondition = " ORDER BY o.badge_number ASC";

        String finalQuery = baseQuery + searchCondition + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Officer officer = new Officer();
                    officer.setOfficerId(rs.getInt("officer_id"));
                    officer.setPersonId(rs.getString("person_id"));
                    officer.setFullName(rs.getString("full_name"));
                    officer.setPhoto(rs.getString("photo"));
                    officer.setRankName(rs.getString("rank_name"));
                    officer.setStationId(rs.getInt("station_id"));
                    officer.setStationName(rs.getString("station_name"));
                    officer.setDateOfJoining(rs.getString("date_of_joining"));
                    officer.setBadgeNumber(rs.getString("badge_number"));
                    officer.setIsOnDuty(rs.getBoolean("is_on_duty"));
                    officer.setStatus(rs.getString("status"));

                    officerList.add(officer);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error loading filtered officers: " + e.getMessage());
            System.err.println("DAO Error in getFilteredOfficers: " + e.getMessage());
        }
        return officerList;
    }

    // filter station name
    public static List<Station> getFilteredStations() {
        List<Station> stationList = new ArrayList<>();

        String baseQuery = "SELECT station_id, station_name, state, city, district, pin_code, phone, email, status FROM station_details  ";

        String searchCondition = "";
        if (GlobalSession.searchQuery != null && !GlobalSession.searchQuery.isBlank()) {
            String search = GlobalSession.searchQuery.trim();
            searchCondition = " WHERE (station_name LIKE '%" + search + "%' OR phone LIKE '%" + search + "%' OR email LIKE '%" + search + "%' OR pin_code LIKE '%" + search + "%')";
        }

        String sortCondition = " ORDER BY station_name ASC";

        String finalQuery = baseQuery + searchCondition + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Station station = new Station();
                    station.setStationId(rs.getInt("station_id"));
                    station.setStationName(rs.getString("station_name"));
                    station.setState(rs.getString("state"));
                    station.setCity(rs.getString("city"));
                    station.setDistrict(rs.getString("district"));
                    station.setPinCode(rs.getString("pin_code"));
                    station.setPhone(rs.getString("phone"));
                    station.setEmail(rs.getString("email"));
                    station.setStatus(rs.getString("status"));

                    stationList.add(station);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching filtered stations: " + e.getMessage());
            System.err.println("DAO Error in getFilteredStations: " + e.getMessage());
        }
        return stationList;
    }

    // filter complaints
    public static List<Complaint> getFilteredComplaints() {
        List<Complaint> complaintList = new ArrayList<>();

        String baseQuery = "SELECT c.complaint_id, c.topic, c.status, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ', p.last_name) AS complainant_name, p.photo AS complainant_photo, c.type, c.description, DATE_FORMAT(c.date_recorded, '%d-%m-%Y') AS date_recorded, TIME_FORMAT(c.time_recorded, '%h:%i %p') AS time_recorded, CONCAT(po.first_name, ' ', COALESCE(NULLIF(po.middle_name, ''), ''), ' ', po.last_name) AS recorded_by_name, po.photo AS recorded_by_photo, s.station_name FROM complaint_details c JOIN personal_details p ON c.person_id = p.person_id JOIN officer_details o ON c.recorded_by = o.officer_id JOIN personal_details po ON o.person_id = po.person_id JOIN station_details s ON c.station_id = s.station_id";

        String searchCondition = "";
        if (GlobalSession.searchQuery != null && !GlobalSession.searchQuery.isBlank()) {
            String search = GlobalSession.searchQuery.trim();
            searchCondition = " WHERE (c.topic LIKE '%" + search + "%' OR p.first_name LIKE '%" + search + "%' OR p.middle_name LIKE '%" + search + "%' OR p.last_name LIKE '%" + search + "%')";
        }

        String stationCondition = "";
        if (GlobalSession.stationId != null) {
            stationCondition = (searchCondition.isEmpty() ? " WHERE " : " AND ") + "c.station_id = ?";
        }

        String sortCondition = " ORDER BY c.date_recorded DESC";

        String finalQuery = baseQuery + searchCondition + stationCondition + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            if (GlobalSession.stationId != null) {
                ps.setInt(1, GlobalSession.stationId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Complaint complaint = new Complaint();

                    complaint.setComplaintId(rs.getInt("complaint_id"));
                    complaint.setTopic(rs.getString("topic"));
                    complaint.setStatus(rs.getString("status"));
                    complaint.setComplainantName(rs.getString("complainant_name"));
                    complaint.setComplainantPhoto(rs.getString("complainant_photo"));
                    complaint.setType(rs.getString("type"));
                    complaint.setDescription(rs.getString("description"));
                    complaint.setDateRecorded(rs.getString("date_recorded"));
                    complaint.setTimeRecorded(rs.getString("time_recorded"));
                    complaint.setRecordedByName(rs.getString("recorded_by_name"));
                    complaint.setRecordedByPhoto(rs.getString("recorded_by_photo"));
                    complaint.setStationName(rs.getString("station_name"));

                    complaintList.add(complaint);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching complaints: " + e.getMessage());
            System.out.println("ComplaintDAO Error: " + e.getMessage());
        }
        return complaintList;
    }

     // filter complaint by id
    public static Complaint getFilteredComplaintsById(Integer complaintId) {
        Complaint complaint = new Complaint();

        String baseQuery = "SELECT c.complaint_id, c.topic, c.status, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ', p.last_name) AS complainant_name, p.photo AS complainant_photo, c.type, c.description, DATE_FORMAT(c.date_recorded, '%d-%m-%Y') AS date_recorded, TIME_FORMAT(c.time_recorded, '%h:%i %p') AS time_recorded, CONCAT(po.first_name, ' ', COALESCE(NULLIF(po.middle_name, ''), ''), ' ', po.last_name) AS recorded_by_name, po.photo AS recorded_by_photo, s.station_name FROM complaint_details c JOIN personal_details p ON c.person_id = p.person_id JOIN officer_details o ON c.recorded_by = o.officer_id JOIN personal_details po ON o.person_id = po.person_id JOIN station_details s ON c.station_id = s.station_id where complaint_id = ?";



        String finalQuery = baseQuery;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            
                ps.setInt(1, complaintId);
            
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                    complaint.setComplaintId(rs.getInt("complaint_id"));
                    complaint.setTopic(rs.getString("topic"));
                    complaint.setStatus(rs.getString("status"));
                    complaint.setComplainantName(rs.getString("complainant_name"));
                    complaint.setComplainantPhoto(rs.getString("complainant_photo"));
                    complaint.setType(rs.getString("type"));
                    complaint.setDescription(rs.getString("description"));
                    complaint.setDateRecorded(rs.getString("date_recorded"));
                    complaint.setTimeRecorded(rs.getString("time_recorded"));
                    complaint.setRecordedByName(rs.getString("recorded_by_name"));
                    complaint.setRecordedByPhoto(rs.getString("recorded_by_photo"));
                    complaint.setStationName(rs.getString("station_name"));
                    
                 
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching complaint: " + e.getMessage());
            System.out.println("ComplaintDAO Error: " + e.getMessage());
        }
        return complaint;
    }
    
    // filter suspects
    public static List<Suspect> getFilteredSuspects() {
        List<Suspect> suspectList = new ArrayList<>();

        String baseQuery = "SELECT s.suspect_id, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ' , p.last_name) AS full_name, p.photo, cd.topic AS complaint_topic, cd.type AS complaint_type, cd.station_id FROM suspect_details s JOIN personal_details p ON s.person_id = p.person_id JOIN complaint_details cd ON s.complaint_id = cd.complaint_id";

        // Search filters (full name + topic)
        String searchCondition = "";
        if (GlobalSession.searchQuery != null && !GlobalSession.searchQuery.isBlank()) {
            String search = GlobalSession.searchQuery.trim();
            searchCondition = " WHERE (p.first_name LIKE '%" + search + "%'OR p.middle_name LIKE '%" + search + "%' OR p.last_name LIKE '%" + search + "%' OR cd.topic LIKE '%" + search + "%')";
        }

        String stationCondition = "";
        if (GlobalSession.stationId != null) {
            stationCondition = (searchCondition.isEmpty() ? " WHERE " : " AND ") + "cd.station_id = ?";
        }

        String sortCondition = " ORDER BY p.first_name ASC, p.middle_name ASC, p.last_name ASC";

        String finalQuery = baseQuery + searchCondition + stationCondition + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            if (GlobalSession.stationId != null) {
                ps.setInt(1, GlobalSession.stationId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Suspect suspect = new Suspect();
                    suspect.setSuspectId(rs.getInt("suspect_id"));
                    suspect.setFullName(rs.getString("full_name"));
                    suspect.setPhoto(rs.getString("photo"));
                    suspect.setComplaintTopic(rs.getString("complaint_topic"));
                    suspect.setComplaintType(rs.getString("complaint_type"));

                    suspectList.add(suspect);
                }
            }

        } catch (SQLException e) {
            Helper.showError("Error fetching filtered suspects: " + e.getMessage());
            System.err.println("DAO Error in getFilteredSuspects: " + e.getMessage());
        }
        return suspectList;
    }

    // filter suspects by id
    public static List<Suspect> getFilteredSuspectsById(Integer complaintId) {
        List<Suspect> suspectList = new ArrayList<>();

        String baseQuery = "SELECT s.suspect_id, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ' , p.last_name) AS full_name, p.photo, cd.topic AS complaint_topic, cd.type AS complaint_type, cd.station_id FROM suspect_details s JOIN personal_details p ON s.person_id = p.person_id JOIN complaint_details cd ON s.complaint_id = cd.complaint_id where s.complaint_id = ? ";

        String sortCondition = "  ORDER BY p.first_name ASC, p.middle_name ASC, p.last_name ASC";

        String finalQuery = baseQuery   + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
           
                ps.setInt(1, complaintId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Suspect suspect = new Suspect();
                    suspect.setSuspectId(rs.getInt("suspect_id"));
                    suspect.setFullName(rs.getString("full_name"));
                    suspect.setPhoto(rs.getString("photo"));
                    suspect.setComplaintTopic(rs.getString("complaint_topic"));
                    suspect.setComplaintType(rs.getString("complaint_type"));

                    suspectList.add(suspect);
                }
            }

        } catch (SQLException e) {
            Helper.showError("Error fetching filtered suspects: " + e.getMessage());
            System.err.println("DAO Error in getFilteredSuspects: " + e.getMessage());
        }
        return suspectList;
    }
    
    // filter statements
    public static List<Statement> getFilteredStatements() {
        List<Statement> statementList = new ArrayList<>();

        String baseQuery = "SELECT st.statement_id, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ', p.last_name) AS full_name, p.photo, st.statement, cd.topic AS complaint_topic, cd.type AS complaint_type, cd.station_id FROM statement_details st JOIN personal_details p ON st.person_id = p.person_id JOIN complaint_details cd ON st.complaint_id = cd.complaint_id";

        String searchCondition = "";
        if (GlobalSession.searchQuery != null && !GlobalSession.searchQuery.isBlank()) {
            String search = GlobalSession.searchQuery.trim();
            searchCondition = " WHERE (p.first_name LIKE '%" + search + "%' OR p.middle_name LIKE '%" + search + "%' OR p.last_name LIKE '%" + search + "%' OR cd.topic LIKE '%" + search + "%')";
        }

        String stationCondition = "";
        if (GlobalSession.stationId != null) {
            stationCondition = (searchCondition.isEmpty() ? " WHERE " : " AND ") + "cd.station_id = ?";
        }

        String sortCondition = " ORDER BY p.first_name ASC, p.middle_name ASC, p.last_name ASC";

        String finalQuery = baseQuery + searchCondition + stationCondition + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            if (!stationCondition.isEmpty()) {
                ps.setInt(1, GlobalSession.stationId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Statement statement = new Statement();
                    statement.setStatementId(rs.getInt("statement_id"));
                    statement.setFullName(rs.getString("full_name"));
                    statement.setPhoto(rs.getString("photo"));
                    statement.setStatement(rs.getString("statement"));
                    statement.setComplaintTopic(rs.getString("complaint_topic"));
                    statement.setComplaintType(rs.getString("complaint_type"));
                    statementList.add(statement);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching filtered statements: " + e.getMessage());
            System.err.println("DAO Error in getFilteredStatements: " + e.getMessage());
        }
        return statementList;
    }

    public static List<Statement> getFilteredStatementsById(Integer complaintId) {
        List<Statement> statementList = new ArrayList<>();

        String baseQuery = "SELECT st.statement_id, CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ', p.last_name) AS full_name, p.photo, st.statement, cd.topic AS complaint_topic, cd.type AS complaint_type, cd.station_id FROM statement_details st JOIN personal_details p ON st.person_id = p.person_id JOIN complaint_details cd ON st.complaint_id = cd.complaint_id where cd.complaint_id = ?";




        String sortCondition = " ORDER BY p.first_name ASC, p.middle_name ASC, p.last_name ASC";

        String finalQuery = baseQuery + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            
                ps.setInt(1, complaintId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Statement statement = new Statement();
                    statement.setStatementId(rs.getInt("statement_id"));
                    statement.setFullName(rs.getString("full_name"));
                    statement.setPhoto(rs.getString("photo"));
                    statement.setStatement(rs.getString("statement"));
                    statement.setComplaintTopic(rs.getString("complaint_topic"));
                    statement.setComplaintType(rs.getString("complaint_type"));
                    statementList.add(statement);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching filtered statements: " + e.getMessage());
            System.err.println("DAO Error in getFilteredStatements: " + e.getMessage());
        }
        return statementList;
    }
    
    public static List<Evidence> getFilteredEvidence() {
        List<Evidence> evidenceList = new ArrayList<>();

        String baseQuery = "SELECT ed.evidence_id, ed.title, ed.description, ed.type, ed.storage_location, cd.topic AS complaint_topic, cd.type AS complaint_type, cd.station_id FROM evidence_details ed JOIN complaint_details cd ON ed.complaint_id = cd.complaint_id";

        String searchCondition = "";
        if (GlobalSession.searchQuery != null && !GlobalSession.searchQuery.isBlank()) {
            String search = GlobalSession.searchQuery.trim();
            searchCondition = " WHERE (ed.title LIKE '%" + search + "%' OR cd.topic LIKE '%" + search + "%')";
        }

        String stationCondition = "";
        if (GlobalSession.stationId != null) {
            stationCondition = (searchCondition.isEmpty() ? " WHERE " : " AND ") + "cd.station_id = ?";
        }

        String sortCondition = " ORDER BY ed.title ASC";

        String finalQuery = baseQuery + searchCondition + stationCondition + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            if (GlobalSession.stationId != null) {
                ps.setInt(1, GlobalSession.stationId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Evidence evidence = new Evidence();
                    evidence.setEvidenceId(rs.getInt("evidence_id"));
                    evidence.setTitle(rs.getString("title"));
                    evidence.setDescription(rs.getString("description"));
                    evidence.setType(rs.getString("type"));
                    evidence.setStorageLocation(rs.getString("storage_location"));
                    evidence.setComplaintTopic(rs.getString("complaint_topic"));
                    evidence.setComplaintType(rs.getString("type"));
                    evidenceList.add(evidence);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching filtered evidence: " + e.getMessage());
            System.err.println("DAO Error in getFilteredEvidence: " + e.getMessage());
        }
        return evidenceList;
    }
    
    public static List<Evidence> getFilteredEvidenceById(Integer complaintId) {
        List<Evidence> evidenceList = new ArrayList<>();

        String baseQuery = "SELECT ed.evidence_id, ed.title, ed.description, ed.type, ed.storage_location, cd.topic AS complaint_topic, cd.type AS complaint_type, cd.station_id FROM evidence_details ed JOIN complaint_details cd ON ed.complaint_id = cd.complaint_id where cd.complaint_id = ?";


        String sortCondition = " ORDER BY ed.title ASC";

        String finalQuery = baseQuery + sortCondition;

        try (PreparedStatement ps = conn.prepareStatement(finalQuery)) {
            
                ps.setInt(1, complaintId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Evidence evidence = new Evidence();
                    evidence.setEvidenceId(rs.getInt("evidence_id"));
                    evidence.setTitle(rs.getString("title"));
                    evidence.setDescription(rs.getString("description"));
                    evidence.setType(rs.getString("type"));
                    evidence.setStorageLocation(rs.getString("storage_location"));
                    evidence.setComplaintTopic(rs.getString("complaint_topic"));
                    evidence.setComplaintType(rs.getString("type"));
                    evidenceList.add(evidence);
                }
            }
        } catch (SQLException e) {
            Helper.showError("Error fetching filtered evidence: " + e.getMessage());
            System.err.println("DAO Error in getFilteredEvidence: " + e.getMessage());
        }
        return evidenceList;
    }
    
}

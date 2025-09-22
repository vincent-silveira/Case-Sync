package dao.fetch;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import data.model.Complaint;
import data.model.Evidence;
import data.model.Officer;
import data.model.Statement;
import data.model.Station;
import data.model.Suspect;
import utility.database.ConnectionDB;
import utility.database.DateUtil;

public class FetchFormValues extends ConnectionDB {

    // Fetch single officer by officer id 
    public static Officer getOfficerById(int officerId) {
        Officer officer = null;

        String query = """
        SELECT 
            o.officer_id, 
            o.person_id, 
            CONCAT(p.first_name, ' ', COALESCE(NULLIF(p.middle_name, ''), ''), ' ', p.last_name) AS full_name, 
            p.photo AS photo_path, 
            o.rank_name, 
            o.station_id, 
            CONCAT(s.station_name, ' - ', s.district) AS station_name, 
            DATE_FORMAT(o.date_of_joining, '%d-%m-%Y') AS date_of_joining, 
            o.badge_number
        FROM officer_details o
        JOIN personal_details p ON o.person_id = p.person_id
        JOIN station_details s ON o.station_id = s.station_id
        WHERE o.officer_id = ?
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, officerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    officer = new Officer();
                    officer.setOfficerId(rs.getInt("officer_id"));
                    officer.setPersonId(rs.getString("person_id"));
                    officer.setFullName(rs.getString("full_name"));
                    officer.setPhoto(rs.getString("photo_path"));
                    officer.setRankName(rs.getString("rank_name"));
                    officer.setStationId(rs.getInt("station_id"));
                    officer.setStationName(rs.getString("station_name"));
                    String dateFormatted = DateUtil.formatToLongMonth(rs.getString("date_of_joining"));
                    officer.setDateOfJoining(dateFormatted);
                    officer.setBadgeNumber(rs.getString("badge_number"));
                }
            }
        } catch (SQLException e) {

            System.out.println("(Fetch Form Values) -> Error in fetching officer details: " + e.getMessage());
            e.printStackTrace();
        }

        return officer;
    }

    // Fetch single station by station id   
    public static Station getStationById(Integer stationId) {
        Station station = null;

        String query = "SELECT station_id, station_name, phone, email, state, city, district, pin_code FROM station_details WHERE station_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stationId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    station = new Station();
                    station.setStationId(rs.getInt("station_id"));
                    station.setStationName(rs.getString("station_name"));
                    station.setPhone(rs.getString("phone"));
                    station.setEmail(rs.getString("email"));
                    station.setState(rs.getString("state"));
                    station.setCity(rs.getString("city"));
                    station.setDistrict(rs.getString("district"));
                    station.setPinCode(rs.getString("pin_code"));
                }
            }

        } catch (SQLException e) {

            System.out.println("(Fetch Form Values) -> Error in fetching station details: " + e.getMessage());
        }

        return station;
    }

    // Fetch single complaint by complaint id
    public static Complaint getComplaintById(int complaintId) {
        Complaint complaint = null;

        String query = """
        SELECT 
            c.complaint_id,
            c.person_id,
            CONCAT(p.first_name, ' ', COALESCE(NULLIF(p.middle_name, ''), ''), ' ', p.last_name) AS full_name,
            p.photo AS photo_path,
            c.topic,
            c.type,
            c.description
        FROM complaint_details c
        JOIN personal_details p ON c.person_id = p.person_id
        WHERE c.complaint_id = ?
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    complaint = new Complaint();
                    complaint.setComplaintId(rs.getInt("complaint_id"));
                    complaint.setComplainantId(rs.getString("person_id"));
                    complaint.setComplainantName(rs.getString("full_name"));
                    complaint.setComplainantPhoto(rs.getString("photo_path"));
                    complaint.setTopic(rs.getString("topic"));
                    complaint.setType(rs.getString("type"));
                    complaint.setDescription(rs.getString("description"));
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Form Values) -> Error in fetching complaint details: " + e.getMessage());
            e.printStackTrace();
        }

        return complaint;
    }

    // Fetch single suspect by suspect id
    public static Suspect getSuspectById(int suspectId) {
        Suspect suspect = null;

        String query = """
    SELECT 
        s.suspect_id,
        s.person_id,
        CONCAT(p.first_name, ' ', COALESCE(NULLIF(p.middle_name, ''), ''), ' ', p.last_name) AS full_name,
        p.photo AS photo_path,
        s.complaint_id,
        c.topic AS complaint_topic
    FROM suspect_details s
    JOIN personal_details p ON s.person_id = p.person_id
    JOIN complaint_details c ON s.complaint_id = c.complaint_id
    WHERE s.suspect_id = ?
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, suspectId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    suspect = new Suspect();
                    suspect.setSuspectId(rs.getInt("suspect_id"));
                    suspect.setPersonId(rs.getString("person_id"));
                    suspect.setFullName(rs.getString("full_name"));
                    suspect.setPhoto(rs.getString("photo_path"));
                    suspect.setComplaintId(rs.getInt("complaint_id"));
                    suspect.setComplaintTopic(rs.getString("complaint_topic"));
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Form Values) -> Error in fetching suspect details: " + e.getMessage());
            e.printStackTrace();
        }

        return suspect;
    }

    // Fetch single statement by statement id
    public static Statement getStatementById(int statementId) {
        Statement statement = null;

        String query = """
        SELECT 
            s.statement_id,
            s.person_id,
            CONCAT(p.first_name, ' ', COALESCE(NULLIF(p.middle_name, ''), ''), ' ', p.last_name) AS full_name,
            p.photo AS photo_path,
            s.complaint_id,
            c.topic AS complaint_topic,
            s.statement
        FROM statement_details s
        JOIN personal_details p ON s.person_id = p.person_id
        JOIN complaint_details c ON s.complaint_id = c.complaint_id
        WHERE s.statement_id = ?
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, statementId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    statement = new Statement();
                    statement.setStatementId(rs.getInt("statement_id"));
                    statement.setPersonId(rs.getString("person_id"));
                    statement.setFullName(rs.getString("full_name"));
                    statement.setPhoto(rs.getString("photo_path"));
                    statement.setComplaintId(rs.getInt("complaint_id"));
                    statement.setComplaintTopic(rs.getString("complaint_topic"));
                    statement.setStatement(rs.getString("statement"));
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Form Values) -> Error in fetching statement details: " + e.getMessage());
            e.printStackTrace();
        }

        return statement;
    }

    // Fetch single evidence by evidence id
    public static Evidence getEvidenceById(int evidenceId) {
        Evidence evidence = null;

        String query = """
    SELECT 
        e.evidence_id,
        e.complaint_id,
        e.title,
        e.type,
        e.storage_location,
        e.description,
        c.topic AS complaint_topic  -- Join with complaint_details to get the topic
    FROM evidence_details e
    JOIN complaint_details c ON e.complaint_id = c.complaint_id
    WHERE e.evidence_id = ?
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, evidenceId); // Set the evidenceId as the query parameter

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    evidence = new Evidence();
                    evidence.setEvidenceId(rs.getInt("evidence_id"));
                    evidence.setComplaintId(rs.getInt("complaint_id"));
                    evidence.setTitle(rs.getString("title"));
                    evidence.setType(rs.getString("type"));
                    evidence.setStorageLocation(rs.getString("storage_location"));
                    evidence.setDescription(rs.getString("description"));
                    evidence.setComplaintTopic(rs.getString("complaint_topic"));
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Form Values) -> Error in fetching evidence details: " + e.getMessage());
            e.printStackTrace();
        }

        return evidence;
    }

}

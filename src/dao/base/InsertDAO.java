package dao.base;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import data.model.Complaint;
import data.model.Evidence;
import data.model.Officer;
import data.model.Statement;
import data.model.Station;
import data.model.Suspect;
import utility.database.ConnectionDB;

public class InsertDAO extends ConnectionDB {

    // Insert Officers
    public static boolean insertOfficer(Officer officer) {
        String query = "INSERT INTO officer_details (person_id, station_id, badge_number, rank_name, date_of_joining) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, officer.getPersonId());
            ps.setInt(2, officer.getStationId());
            ps.setString(3, officer.getBadgeNumber());
            ps.setString(4, officer.getRankName());
            ps.setDate(5, officer.getFormattedDate());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(Insert DAO) -> Error inserting officer: " + e.getMessage());
            return false;
        }
    }

    // Insert Station
    public static boolean insertStation(Station station) {
        String query = "INSERT INTO station_details (station_name, phone, email, state, city, district, pin_code) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, station.getStationName());
            ps.setString(2, station.getPhone());
            ps.setString(3, station.getEmail());
            ps.setString(4, station.getState());
            ps.setString(5, station.getCity());
            ps.setString(6, station.getDistrict());
            ps.setString(7, station.getPinCode());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("(Insert DAO) -> Error inserting station: " + e.getMessage());
            return false;
        }
    }

    // Insert Complaint
    public static boolean insertComplaint(Complaint complaint) {

        String query = "INSERT INTO complaint_details (person_id, topic, type, description, recorded_by, station_id) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, complaint.getComplainantId());
            ps.setString(2, complaint.getTopic());
            ps.setString(3, complaint.getType());
            ps.setString(4, complaint.getDescription());
            ps.setInt(5, complaint.getRecordedBy());
            ps.setInt(6, complaint.getStationId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(Insert DAO) -> Error inserting complaint: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Insert Suspect
    public static boolean insertSuspect(Suspect suspect) {
        String query = "INSERT INTO suspect_details (complaint_id, person_id) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, suspect.getComplaintId());
            ps.setString(2, suspect.getPersonId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {

            System.out.println("(Insert DAO) -> Error inserting suspect:" + e.getMessage());
            return false;
        }
    }

    // Insert Statement
    public static boolean insertStatement(Statement statement) {
        String query = "INSERT INTO statement_details (complaint_id, person_id, statement, recorded_by) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, statement.getComplaintId());
            ps.setString(2, statement.getPersonId());
            ps.setString(3, statement.getStatement());
            ps.setInt(4, statement.getRecordedBy());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {

            System.err.println("(Insert DAO) -> Error inserting statement:" + e.getMessage());
            return false;
        }
    }

    // Insert Evidence
    public static boolean insertEvidence(Evidence evidence) {
        String query = "INSERT INTO evidence_details (complaint_id, title, type, storage_location, description, recorded_by) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, evidence.getComplaintId());
            ps.setString(2, evidence.getTitle());
            ps.setString(3, evidence.getType());
            ps.setString(4, evidence.getStorageLocation());
            ps.setString(5, evidence.getDescription());
            ps.setInt(6, evidence.getRecordedBy());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {

            System.out.println("(Insert DAO) -> Error inserting evidence:" + e.getMessage());
            return false;
        }
    }

}

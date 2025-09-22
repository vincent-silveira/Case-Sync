package dao.base;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class DeleteDAO extends ConnectionDB {

    // Delete officer
    public static boolean deleteOfficer(Integer officerId) {
        String query = "DELETE FROM officer_details WHERE officer_id = ?;";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, officerId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(DeleteDAO) -> Error deleting officer: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Delete station
    public static boolean deleteStation(Integer stationId) {
        String query = "DELETE FROM station_details WHERE station_id = ?;";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stationId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(DeleteDAO) -> Error deleting station: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Delete complaint
    public static boolean deleteComplaint(Integer complaintId) {
        String query = "DELETE FROM complaint_details WHERE complaint_id = ?;";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, complaintId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(DeleteDAO) -> Error deleting complaint: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Delete suspect
    public static boolean deleteSuspect(Integer suspectId) {
        String query = "DELETE FROM suspect_details WHERE suspect_id = ?;";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, suspectId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(DeleteDAO) -> Error deleting suspect: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Delete statement
    public static boolean deleteStatement(Integer statementId) {
        String query = "DELETE FROM statement_details WHERE statement_id = ?;";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, statementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(DeleteDAO) -> Error deleting statement: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Delete evidence
    public static boolean deleteEvidence(Integer evidenceId) {
        String query = "DELETE FROM evidence_details WHERE evidence_id = ?;";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, evidenceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(DeleteDAO) -> Error deleting evidence: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

}

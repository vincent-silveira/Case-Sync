package dao.base.edit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class StatementUpdateDAO extends ConnectionDB {

    // Update statement by statement ID
    public static boolean updateStatement(Integer statementId, String newStatement) {
        String query = "UPDATE statement_details SET statement = ? WHERE statement_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newStatement);
            ps.setInt(2, statementId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Statement Update DAO) -> Error while updating statement: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update statement's person
    public static boolean updateStatementPerson(Integer statementId, String newPersonId) {
        String query = "UPDATE statement_details SET person_id = ? WHERE statement_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newPersonId);
            ps.setInt(2, statementId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Statement Update DAO) -> Error while updating statement person: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update statement's complaint
    public static boolean updateStatementComplaint(Integer statementId, Integer newComplaintId) {
        String query = "UPDATE statement_details SET complaint_id = ? WHERE statement_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, newComplaintId);
            ps.setInt(2, statementId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Statement Update DAO) -> Error while updating statement complaint: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

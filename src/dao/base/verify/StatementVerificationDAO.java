package dao.base.verify;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class StatementVerificationDAO extends ConnectionDB {

    // Checks if a statement with the same complaint_id, person_id, and statement text already exists (excluding the current statement for editing)
    public static boolean isStatementDuplicate(Integer complaintId, String personId, String statementText, Integer statementId) {
        String query = """
        SELECT COUNT(*) FROM statement_details 
        WHERE complaint_id = ? 
          AND person_id = ?
          AND statement = ?
    """;

        if (statementId != null) {
            query += " AND statement_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, complaintId);
            ps.setString(2, personId);
            ps.setString(3, statementText);

            if (statementId != null) {
                ps.setInt(4, statementId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("(StatementVerificationDAO) -> Error in checking if statement is duplicate: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

}

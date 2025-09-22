package dao.others;

import utility.database.ConnectionDB;
import utility.database.PasswordEncryptionUtil;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CredentialsDAO extends ConnectionDB {

    // authenticate if admin
    public static boolean isAdmin(String username, String password) {
        String query = "SELECT * FROM admin_credentials WHERE username = ? AND password_hash = ?";
        String passwordHash = PasswordEncryptionUtil.hashPassword(password);
        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // authenticate if officer
    public static boolean isOfficer(String email, String password) {
        String query = """
            SELECT * FROM officer_credentials oc
            JOIN officer_details od ON oc.officer_id = od.officer_id
            JOIN personal_details pd ON od.person_id = pd.person_id
            WHERE pd.email = ? AND oc.password_hash = ?
        """;
        String passwordHash = PasswordEncryptionUtil.hashPassword(password);
        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, email);
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // get admin details!
    public static String getAdminFullName(String username) {
        String query = "SELECT p.first_name, p.middle_name, p.last_name "
                + "FROM admin_credentials a "
                + "JOIN personal_details p ON a.person_id = p.person_id "
                + "WHERE a.username = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");

                return (middleName == null || middleName.trim().isEmpty())
                        ? firstName + " " + lastName
                        : firstName + " " + middleName + " " + lastName;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // get admin photo!
    public static String getAdminPhoto(String username) {
        String query = "SELECT photo FROM personal_details WHERE email = ?"; // Assuming email is the username
        String photoPath = null;

        try (
                PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                photoPath = rs.getString("photo");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return photoPath;
    }

    // get officer id by email
    public static int getOfficerIdByEmail(String email) {
        String query = """
                       SELECT o.officer_id 
                FROM officer_details o 
                JOIN personal_details p ON o.person_id = p.person_id 
                WHERE p.email = ?
                       """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("officer_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // get officer name
    public static String getOfficerFullName(int officerId) {
        String query = """
                   SELECT p.first_name, p.middle_name, p.last_name 
                   FROM officer_details o 
                   JOIN personal_details p ON o.person_id = p.person_id 
                   WHERE o.officer_id = ?
                   """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, officerId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");

                return (middleName == null || middleName.trim().isEmpty())
                        ? firstName + " " + lastName
                        : firstName + " " + middleName + " " + lastName;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // get officer photo
    public static String getOfficerPhoto(int officerId) {
        String query = """
                       SELECT p.photo 
                FROM officer_details o 
                JOIN personal_details p ON o.person_id = p.person_id 
                WHERE o.officer_id = ?
                       """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, officerId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("photo");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // get officer station
    public static int getOfficerStationId(int officerId) {
        String query = "SELECT station_id FROM officer_details WHERE officer_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, officerId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("station_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

}

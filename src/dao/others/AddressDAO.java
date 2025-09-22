package dao.others;

import data.model.Address;
import utility.database.ConnectionDB;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AddressDAO extends ConnectionDB {

    public static Address searchAddress(String state, String city, String district, String pinCode) {
        Address address = new Address();

        address.setState(fetchColumn("state", state, city, district, pinCode));
        address.setCity(fetchColumn("city", state, city, district, pinCode));
        address.setDistrict(fetchColumn("district", state, city, district, pinCode));
        address.setPinCode(fetchColumn("pin_code", state, city, district, pinCode));

        return address;
    }

    private static List<String> fetchColumn(String column, String state, String city, String district, String pinCode) {
        List<String> results = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT DISTINCT " + column + " FROM address_details WHERE 1=1");

        // List<String> conditions = new ArrayList<>();
        List<String> params = new ArrayList<>();

        if (state != null && !state.trim().isEmpty()) {
            query.append(" AND state LIKE ?");
            params.add("%" + state + "%");
        }
        if (city != null && !city.trim().isEmpty()) {
            query.append(" AND city LIKE ?");
            params.add("%" + city + "%");
        }
        if (district != null && !district.trim().isEmpty()) {
            query.append(" AND district LIKE ?");
            params.add("%" + district + "%");
        }
        if (pinCode != null && !pinCode.trim().isEmpty()) {
            query.append(" AND pin_code LIKE ?");
            params.add("%" + pinCode + "%");
        }

        query.append(" ORDER BY ").append(column);

        try (PreparedStatement ps = conn.prepareStatement(query.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                results.add(rs.getString(1));
            }

        } catch (Exception e) {
            System.out.println("Error in AddressDAO -> fetchColumn(" + column + ")");
            e.printStackTrace();
        }

        return results;
    }
}

import java.sql.*;
import java.util.ArrayList;

public class busDAO {

    public ArrayList<Bus> getAllBuses() {
        ArrayList<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM buses";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Bus bus = new Bus(
                        rs.getInt("bus_no"),
                        rs.getInt("capacity"),
                        rs.getBoolean("air_conditioner")
                );
                buses.add(bus);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buses;
    }

    public int getBusCapacity(int busNo) {
        String sql = "SELECT capacity FROM buses WHERE bus_no = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, busNo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("capacity");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

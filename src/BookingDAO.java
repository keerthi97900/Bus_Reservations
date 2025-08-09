import java.sql.*;
import java.util.Date;

public class BookingDAO {

    public boolean isAvailable(int busNo, Date date) {
        busDAO busDAO = new busDAO();
        int capacity = busDAO.getBusCapacity(busNo);

        String sql = "SELECT COUNT(*) AS booked FROM bookings WHERE bus_no = ? AND date = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, busNo);
            stmt.setDate(2, new java.sql.Date(date.getTime()));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int booked = rs.getInt("booked");
                return booked < capacity;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void saveBooking(Booking booking) {
        String sql = "INSERT INTO bookings (passenger_name, bus_no, date) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, booking.passengerName);
            stmt.setInt(2, booking.busNo);
            stmt.setDate(3, new java.sql.Date(booking.date.getTime()));

            stmt.executeUpdate();
            System.out.println("✅ Booking saved to database!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

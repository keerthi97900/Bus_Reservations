import java.text.ParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        busDAO busDAO = new busDAO();
        BookingDAO bookingDAO = new BookingDAO();

        Scanner input = new Scanner(System.in);
        int choice = 1;

        while (choice == 1) {
            System.out.println("\nAvailable Buses:");
            ArrayList<Bus> buses = busDAO.getAllBuses();
            for (Bus b : buses) {
                b.displayInfo();
            }

            System.out.println("\nEnter:\n 1 to book \n 2 to exit");
            choice = input.nextInt();

            if (choice == 1) {
                try {
                    Booking booking = new Booking();
                    if (bookingDAO.isAvailable(booking.busNo, booking.date)) {
                        bookingDAO.saveBooking(booking);
                        System.out.println("✅ Booking Successful");
                    } else {
                        System.out.println("❌ Booking Not Available");
                    }
                } catch (ParseException e) {
                    System.out.println("❌ Invalid date format. Please use dd-MM-yyyy.");
                }
            } else {
                System.out.println("Thank you for using the Bus Booking System!");
            }
        }
    }
}

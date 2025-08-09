import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Booking {
    String passengerName;
    int busNo;
    Date date;

    public Booking() throws ParseException {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        passengerName = input.nextLine();

        System.out.print("Enter Bus No: ");
        busNo = input.nextInt();
        input.nextLine(); // clear buffer

        System.out.print("Enter Date (dd-MM-yyyy): ");
        String dateInput = input.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        date = sdf.parse(dateInput);
    }
}

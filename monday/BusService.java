import java.util.Scanner;

class Booking {

    private String passengerName;
    private int busNo;
    private int seatNo;
    private int ticketPrice;
    private static int totalBookings = 0;
    private static int[] bookedSeats = new int[50];
    private static int[] bookedBuses = new int[50];
    public Booking() {
        this.passengerName = "";
        this.busNo = 0;
        this.seatNo = 0;
        this.ticketPrice = 0;
    }
    public Booking(String passengerName) {
        this.passengerName = passengerName;
        this.busNo = 0;
        this.seatNo = 0;
        this.ticketPrice = 0;
    }
    public Booking(String passengerName, int busNo) {
        this.passengerName = passengerName;
        this.busNo = busNo;
        this.seatNo = 0;
        this.ticketPrice = 0;
    }
    public Booking(String passengerName, int busNo,
                   int seatNo, int ticketPrice) {

        this.passengerName = passengerName;
        this.busNo = busNo;
        this.seatNo = seatNo;
        this.ticketPrice = ticketPrice;
    }
    public boolean register() {
        for (int i = 0; i < totalBookings; i++) {

            if (bookedBuses[i] == busNo &&
                bookedSeats[i] == seatNo) {
                    System.out.println("Seat " + seatNo
                        + " is already booked in Bus " + busNo);

                return false;
            }
        }

        bookedBuses[totalBookings] = busNo;
        bookedSeats[totalBookings] = seatNo;
        totalBookings++;
        return true;
    }
    public int totalPrice() {
        return ticketPrice;
    }
    public void displayBookingDetails() {

        System.out.println("===== BUS TICKET =====");
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Bus Number     : " + busNo);
        System.out.println("Seat Number    : " + seatNo);
        System.out.println("Ticket Price   : " + totalPrice());
        System.out.println("======================");
        System.out.println("Booking Successful!");
    }
    public void displayTotalBookings() {
        System.out.println("\nTotal Bookings: " + totalBookings);
    }
}

public class BusService {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            sc.nextLine();
            System.out.println("\nCustomer " + i);
            System.out.print("Enter Passenger Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Bus Number: ");
            int bus = sc.nextInt();
            System.out.print("Enter Seat Number: ");
            int seat = sc.nextInt();
            System.out.print("Enter Ticket Price: ");
            int price = sc.nextInt();
            Booking booking = new Booking(name, bus, seat, price);
            if (booking.register()) {
                booking.displayBookingDetails();
            }
        }

        Booking booking = new Booking();
        booking.displayTotalBookings();
        sc.close();
    }
}

import java.util.Scanner;

public class MovieTicketBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String movieName = "Pushpa 2";
        int ticketPrice = 150;

        System.out.println("----- Movie Ticket Booking -----");
        System.out.println("Movie: " + movieName);
        System.out.println("Ticket Price: ₹" + ticketPrice);

        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        int totalAmount = tickets * ticketPrice;

        System.out.println("\n----- Booking Details -----");
        System.out.println("Movie: " + movieName);
        System.out.println("Tickets: " + tickets);
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Booking Successful!");

        sc.close();
    }
}

import java.util.Scanner;
class Movie {
    private int ticketid;
    private String name;
    private double ticketPrice;
    private int totalseats;
    private int bookedSeats;
    private int avaiseats;
    // Constructor
    Movie(int ticketid, String name, double ticketPrice, int totalseats) {
        this.ticketid = ticketid;
        this.name = name;
        this.ticketPrice = ticketPrice;
        this.totalseats = totalseats;
        this.bookedSeats = 0;
        this.avaiseats = totalseats;
    }
    // Book tickets
    void bookTickets(int ntickets) {
        if (ntickets <= 0) {
            System.out.println("Enter a valid number of tickets.");
        }
        else if (ntickets > avaiseats) {
            System.out.println("Sorry! Not enough seats available.");
            System.out.println("Available seats: " + avaiseats);
        }
        else {
            bookedSeats += ntickets;
            avaiseats -= ntickets;
            System.out.println("Tickets booked successfully!");
            System.out.println("Movie Name: " + name);
            System.out.println("Tickets Booked: " + ntickets);
            System.out.println("Total Amount: Rs. " + (ntickets * ticketPrice));
        }
    }
    // Cancel tickets
    void cancelTickets(int ntickets) {
        if (ntickets <= 0) {
            System.out.println("Enter a valid number of tickets.");
        }
        else if (ntickets > bookedSeats) {
            System.out.println("Cannot cancel! Invalid ticket count.");
        }
        else {
            bookedSeats -= ntickets;
            avaiseats += ntickets;
            System.out.println("Tickets cancelled successfully!");
            System.out.println("Cancelled Tickets: " + ntickets);
        }
    }
    // Display available seats
    void displaySeats() {
        System.out.println("\n========== MOVIE DETAILS ==========");
        System.out.println("Ticket ID       : " + ticketid);
        System.out.println("Movie Name      : " + name);
        System.out.println("Ticket Price    : Rs. " + ticketPrice);
        System.out.println("Total Seats     : " + totalseats);
        System.out.println("Booked Seats    : " + bookedSeats);
        System.out.println("Available Seats : " + avaiseats);
        System.out.println("===================================");
    }
}
public class BookMovieTicket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie movie = new Movie(101, "Pushpa 2", 200, 100);
        int choice;
        do {
            System.out.println("\n===== MOVIE TICKET BOOKING =====");
            System.out.println("1. Book Tickets");
            System.out.println("2. Cancel Tickets");
            System.out.println("3. Display Available Seats");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter number of tickets to book: ");
                    int book = sc.nextInt();
                    movie.bookTickets(book);
                    break;
                case 2:
                    System.out.print("Enter number of tickets to cancel: ");
                    int cancel = sc.nextInt();
                    movie.cancelTickets(cancel);
                    break;
                case 3:
                    movie.displaySeats();
                    break;
                case 4:
                    System.out.println("Thank you for booking!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
        sc.close();
    }
}

import java.util.*;

class RailwayBooking {

    static Scanner sc = new Scanner(System.in);

    static String trains[] = {
        "Coimbatore Express",
        "Chennai Express",
        "Kerala Express"
    };

    static int seats[] = {5, 5, 5};

    static String passengers[] = new String[100];
    static int bookedTrain[] = new int[100];
    static int ticketCount = 0;

    public static void viewTrains() {
        System.out.println("\nAvailable Trains:");

        for(int i = 0; i < trains.length; i++) {
            System.out.println(
                (i+1) + ". " + trains[i] +
                " | Available Seats: " + seats[i]
            );
        }
    }

    public static void bookTicket() {
        viewTrains();

        System.out.print("\nEnter train number: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if(choice < 1 || choice > trains.length) {
            System.out.println("Invalid train number.");
            return;
        }

        int index = choice - 1;

        if(seats[index] > 0) {
            System.out.print("Enter passenger name: ");
            String name = sc.nextLine();

            passengers[ticketCount] = name;
            bookedTrain[ticketCount] = index;

            ticketCount++;
            seats[index]--;

            System.out.println("Ticket booked successfully!");
        }
        else {
            System.out.println("No seats available.");
        }
    }

    public static void viewBookings() {
        if(ticketCount == 0) {
            System.out.println("No bookings found.");
            return;
        }

        for(int i = 0; i < ticketCount; i++) {
            System.out.println(
                "Ticket " + (i+1) +
                " | Passenger: " + passengers[i] +
                " | Train: " + trains[bookedTrain[i]]
            );
        }
    }

    public static void cancelTicket() {
        if(ticketCount == 0) {
            System.out.println("No tickets to cancel.");
            return;
        }

        System.out.print("Enter ticket number: ");
        int ticket = sc.nextInt();

        if(ticket < 1 || ticket > ticketCount) {
            System.out.println("Invalid ticket number.");
            return;
        }

        int index = ticket - 1;
        seats[bookedTrain[index]]++;

        for(int i = index; i < ticketCount-1; i++) {
            passengers[i] = passengers[i+1];
            bookedTrain[i] = bookedTrain[i+1];
        }

        ticketCount--;

        System.out.println("Ticket cancelled successfully!");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== RAILWAY BOOKING SYSTEM =====");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Booked Tickets");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    viewTrains();
                    break;

                case 2:
                    bookTicket();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    cancelTicket();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 5);
    }
}
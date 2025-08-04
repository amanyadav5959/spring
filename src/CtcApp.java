import java.util.List;
import java.util.Scanner;

public class CtcApp {

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        new CtcApp().start();
    }

    public void start() {
        while (true) {
            System.out.println("Welcome to CtcApp");
            if (!userService.isLoggedIn()) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid Choice");
                }
            } else {
                showUserMenu();
            }
        }
    }

    public void register() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        System.out.print("Enter password: ");
        String password = scanner.next();
        System.out.print("Enter Full Name: ");
        scanner.nextLine(); // Consume leftover newline
        String fullName = scanner.nextLine();
        System.out.print("Enter Contact: ");
        String contact = scanner.next();

        userService.registerUser(username, password, fullName, contact);
    }

    public void login() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        System.out.print("Enter password: ");
        String password = scanner.next();
        userService.loginUser(username, password);
    }

    private void showUserMenu() {
        while (userService.isLoggedIn()) {
            System.out.println("USER MENU");
            System.out.println("1. Search Train");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View All Trains");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyTickets();
                case 4 -> cancelTicket();
                case 5 -> bookingService.ListAllTrains();
                case 6 -> userService.logOutUser();
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void searchTrain() {
        System.out.println("Enter source: ");
        String source = scanner.next();
        System.out.println("Enter destination: ");
        String destination = scanner.next();

        List<Train> trains = bookingService.searchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No trains found between " + source + " and " + destination);
            return;
        }

        System.out.println("Trains Found:");
        for (Train train:trains) {
            System.out.println(train);
        }

        System.out.print("Do you want to book a ticket? (yes/no): ");
        String choice = scanner.next();
        if (choice.equalsIgnoreCase("yes")) {
            System.out.print("Enter Train ID: ");
            int trainID = scanner.nextInt();
            System.out.print("Enter number of seats: ");
            int seats = scanner.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(), trainID, seats);
            if (ticket != null) {
                System.out.println("Booking Successful!");
                System.out.println(ticket);
            } else {
                System.out.println("Booking failed or insufficient seats.");
            }
        }
    }

    private void bookTicket() {
        System.out.print("Enter source: ");
        String source = scanner.next();
        System.out.print("Enter destination: ");
        String destination = scanner.next();

        List<Train> trains = bookingService.searchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No trains available.");
            return;
        }

        System.out.println("Available trains:");
        for (Train train : trains) {
            System.out.println(train);
        }

        System.out.print("Enter Train ID: ");
        int trainID = scanner.nextInt();
        System.out.print("Enter number of seats: ");
        int seats = scanner.nextInt();

        Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(), trainID, seats);
        if (ticket != null) {
            System.out.println("Booking Successful!");
            System.out.println(ticket);
        } else {
            System.out.println("Booking failed.");
        }
    }

    private void viewMyTickets() {
        List<Ticket> ticketList = bookingService.getTicketByUser(userService.getCurrentUser());

        if (ticketList.isEmpty()) {
            System.out.println("No tickets booked.");
        } else {
            System.out.println("Your Tickets:");
            for (Ticket ticket : ticketList) {
                System.out.println(ticket);
            }
        }
    }

    private void cancelTicket() {
        System.out.print("Enter ticket ID to cancel: ");
        int ticketID = scanner.nextInt();
        bookingService.cancelTicket(ticketID, userService.getCurrentUser());
    }

    private void exitApp() {
        System.out.println("Thank you for using CtcApp!");
        System.exit(0);
    }
}

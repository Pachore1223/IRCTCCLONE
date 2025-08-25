import java.util.List;
import java.util.Scanner;

public class IRCTCAPP {


    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookService bookService = new BookService();


    public static void main(String[] args) {

        new IRCTCAPP().start();


    }

    public void start() {
        while (true) {

            System.out.println("Welcome to IRCTC APP-------");
            if (!userService.islogin()) {
                System.out.println("1.Register");
                System.out.println("2.Login");
                System.out.println("3. Exit");
                System.out.println("Enter choice");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> register();
                    case 2 -> Login();
                    case 3 -> Exit();
                    default -> System.out.println("Invalid choice by User");


                }



            }
            else{
                showUserMenu();
            }

        }
    }

    public void register() {
        System.out.println("Enter user Name");
        String userName = scanner.next();
        System.out.println("Enter user password");
        String password = scanner.next();
        System.out.println("Enter user Full name");
        String fullName = scanner.nextLine();
        System.out.println("Enter user contact");
        String contact = scanner.next();
        userService.registerUser(userName, password, fullName, contact);
    }

    public void Login() {
        System.out.println("Enter user Name");
        String userName = scanner.next();
        System.out.println("Enter user password");
        String password = scanner.next();
        userService.loginUser(userName, password);


    }

    private void showUserMenu() {
        while (userService.islogin()) {

            System.out.println("------User Menu -----");
            System.out.println("1. Search Trains ");
            System.out.println("2. Book Trains :");
            System.out.println("3. view My ticekt:");
            System.out.println("4. CancelTicket ");
            System.out.println("5 view All Tickets ");
            System.out.println("6 Logout");
            System.out.println("Enter choice");
            int choice =scanner.nextInt();

            switch (choice){

                case 1 ->SearchTrain();
                case 2 ->bookTicket();
                case 3 ->viewMyTicket();
                case 4 -> cancelTicket();
                case 5 ->bookService.listOfAllTrain();
                case 6 ->userService.logoutUser();
                default -> System.out.println("invalid choice");




            }

        }

    }
    private  void SearchTrain() {
        System.out.println("Enter Source Station");
        String source = scanner.next();
        System.out.println("Enter Destination");
        String destination = scanner.next();
        List<Train> trains = bookService.SearchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No Train  found  between " + source + " to " + destination);
            return;

        }
        System.out.println("Trains are found");
        for (Train train : trains) {
            System.out.println(train);
        }
        System.out.println("Do you Want to BOOK ticket ?(yes/no);");
        String choice = scanner.next();
        if (choice.equalsIgnoreCase("yes")) {
            System.out.println("Enter Train ID  to Book");
            int TrainId = scanner.nextInt();
            System.out.println("Enter number of Seats  booke");
            int Seats = scanner.nextInt();

            Ticket ticket = new Ticket(bookService.BookTicket(userService.getCurrentUser(), TrainId, Seats);
            if (ticket!= null) {
                System.out.println("Booking ticket Sucessfull");
                System.out.println(ticket);
            }
        }
        else {
                System.out.println("Returning to user  menu");
            }

        }





    private  void bookTicket(){
        System.out.println("Enter Source Station");
        String source = scanner.next();
        System.out.println("Enter Destination");
        String destination = scanner.next();
        List<Train> trains = bookService.SearchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No Trains are available for Booking ");
            return;

        }
        System.out.println("Available Trains ");
        for (Train train:trains) {

            System.out.println(train);
        }
        System.out.println("Enter Train ID  to Book");
        int TrainId = scanner.nextInt();
        System.out.println("Enter number of Seats  booke");
        int Seats = scanner.nextInt();

        Ticket ticket = new Ticket(bookService.BookTicket(userService.getCurrentUser(), TrainId, Seats);
        if (ticket!= null) {
            System.out.println("Booking ticket Sucessfull");
            System.out.println(ticket);
        }


    }
    private void viewMyTicket(){
        List<Ticket>ticketList= bookService.getTicketsByUser(userService.getCurrentUser());
        if (ticketList.isEmpty()){
            System.out.println("No Ticket Booked yet");

        }
        else {
            System.out.println("your Ticekts");
            for (Ticket ticket : ticketList) {
                System.out.println(ticket);
            }

        }

}
private  void  cancelTicket() {
    System.out.println("Enter Train ID  to Book");
    int TicketId = scanner.nextInt();
    bookService.CancelTickets(TicketId, userService.getCurrentUser());

}

private  void Exit(){
    System.out.println("Thankyou for using IRCTC APP");
    System.exit(0);
}
}




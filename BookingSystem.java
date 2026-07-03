import java.util.*;
import java.io.* ;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BookingSystem implements PaymentProcess{
    private Map<String , Admin> admins= new HashMap<>();
    private Map<String , User> users= new HashMap<>();
    private ArrayList<Bus> busList = new ArrayList<>();
    private ArrayList<Tickets> ticketList = new ArrayList<>() ;
    private User currentUser ;
    private FileManager fm = new FileManager();
    private Scanner in = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private boolean isExpired(String departureTime) {
        try {
            LocalDateTime departure = LocalDateTime.parse(departureTime, DATE_FORMATTER);
            return LocalDateTime.now().isAfter(departure);
        } catch (Exception e) {
            return false;
        }
    }

    public BookingSystem() {
            loadData();
        if (admins.isEmpty()) {
            admins.put("admin", new Admin("admin", "123abc"));
        }
    }
    public void mainMenu() {
        int mainChoice;
        do {
            System.out.println("-====== MAIN MENU =====-");
            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            try {
                mainChoice = in.nextInt();
                in.nextLine(); // consume newline

                switch (mainChoice) {
                    case 1: userRegistration(); break;
                    case 2: userLogin(); break;
                    case 3: adminLogin(); break;
                    case 0: break;
                    default: System.out.println("Invalid Choice!"); break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                in.nextLine(); // clear buffer
                mainChoice = -1;
            }
        } while (mainChoice != 0);
    }
    public void userMenu() {
        int choice;
        do {
            System.out.println("\n---------- USER MENU (" + currentUser.getFullName() + ") ------------");
            System.out.println("1. View Available Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View My Tickets");
            System.out.println("0. Logout");
            System.out.print("Choice: ");

            try {
                choice = in.nextInt();
                in.nextLine();
                switch (choice) {
                    case 1: showBuses();
                        break;
                    case 2: bookTicket();
                        break;
                    case 3: cancelTicket();
                        break;
                    case 4: showMyTickets();
                        break;
                    case 0:break;
                    default:
                        System.out.println("Invalid input!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input!");
                in.nextLine();
                choice = -1;
            }
        } while (choice != 0);
        currentUser = null;
    }
    public void adminMenu() {
        int c ;

        do {
            System.out.println("========== ADMIN MENU ============");
            System.out.println("1. Add Buses  ");
            System.out.println("2. View Bus Detail ");
            System.out.println("3. View Bookings ");
            System.out.println("4. Add new Admin ");
            System.out.println("5. View all Admin ");
            System.out.println("6. Remove Admin ");
            System.out.println("0. Logout ");
            System.out.println("Enter choice: ");
            try {
                c = in.nextInt();
                in.nextLine();
                switch (c) {
                    case 1: addBus();
                        break;
                    case 2: showBuses();
                        break;
                    case 3: showAllTickets();
                        break;
                    case 4: addNewAdmin();
                        break;
                    case 5: showAdmins();
                        break;
                    case 6: removeAdmin();
                        break;
                    case 0:  break;
                    default:
                        System.out.println(" choice out of bound !");
                }
            }catch(InputMismatchException e){
                System.out.println("Invalid input, please enter numbers only ! ");
                in.nextLine() ;
                c = -1 ;
            }
        } while (c != 0);

    }
    public void loadData() {
        busList.clear();
        ticketList.clear();
        users.clear();
        admins.clear();

        for (String line : fm.readFromFile("buses.txt")) {
            Bus b = Bus.fromFileString(line);
            if (b != null)
                busList.add(b);
        }

        // Users map
        for (String line : fm.readFromFile("users.txt")) {
            User u = User.fromFileString(line);
            if (u != null) users.put(u.getUsername(), u);
        }

        // Admins map
        for (String line : fm.readFromFile("admins.txt")) {
            Admin a = Admin.fromFileString(line);
            if (a != null) admins.put(a.getUserName(), a);
        }

        // Tickets (Pass busList so it can find Bus objects by ID)
        for (String line : fm.readFromFile("tickets.txt")) {
            Tickets t = Tickets.fromFileString(line, busList);
            if (t != null)
                ticketList.add(t);
        }
    }
    public void saveData() {
        List<String> busData = new ArrayList<>();
        for (Bus b : busList) busData.add(b.toFileString());
        fm.writeAll("buses.txt", busData);

        List<String> ticketData = new ArrayList<>();
        for (Tickets t : ticketList) ticketData.add(t.toFileString());
        fm.writeAll("tickets.txt", ticketData);

        List<String> userData = new ArrayList<>();
        for (User u : users.values()) userData.add(u.toFileString());
        fm.writeAll("users.txt", userData);

        List<String> adminData = new ArrayList<>();
        for (Admin a : admins.values()) adminData.add(a.toFileString());
        fm.writeAll("admins.txt", adminData);
    }
    public void userRegistration() {
        System.out.println("--- User Registration ---");
        System.out.print("Username: ");
        String user = in.nextLine();
        if(users.containsKey(user)) {
            System.out.println("Username already exists!");
            return;
        }
        System.out.print("Password: ");
        String pass = in.nextLine();
        System.out.print("Full Name: ");
        String name = in.nextLine();
        System.out.print("Phone: ");
        String ph = in.nextLine().trim();
        if(ph.startsWith("+2519") || ph.startsWith("+2517")) {
            if (ph.length() == 13) {
                User newUser = new User(user, pass, name, ph);
                users.put(user, newUser);
                saveData();
                System.out.println("Registration Successful!");
            }
        }else
            System.out.println("Registration Unsuccessful!");
    }
    public void userLogin() {
        int attempt = 1 ;
        System.out.print("Username: ");
        String u = in.nextLine();
        if(users.containsKey(u)){
              while(attempt < 4) {
                  System.out.print("Password: ");
                  String p = in.nextLine();
                if (users.containsKey(u) && users.get(u).getPassword().equals(p)) {
                currentUser = users.get(u);
                userMenu();
                return ;
            } else {
                System.out.println("Password incorrect !");
                attempt++ ;
                 }
             } return ;
        }
        System.out.println("User is not registered !");
    }
    public void adminLogin() {
        int attempt = 1;
        System.out.print("Username: ");
        String user = in.nextLine().trim();

        while(attempt<4) {
            System.out.print("Password: ");
            String pass = in.nextLine().trim();

            Admin a = admins.get(user);
            if (a != null && a.getPassword().equals(pass)) {
                adminMenu();
                return ;
            } else {
                System.out.println("Wrong password. Try again");
                attempt++ ;
            }
        }
        System.out.println("Login failed !!");
    }
    public void addNewAdmin() {
        System.out.println("--- Add New Administrator ---");
        System.out.print("Enter New Username: ");
        String username = in.nextLine().trim();

        if (admins.containsKey(username)) {
            System.out.println("  Username already exists!");
            return;
        }

        System.out.print("Enter Password: ");
        String password = in.nextLine().trim();

        Admin newAdmin = new Admin(username, password);
        admins.put(username, newAdmin);
        saveData();
        System.out.println("Admin '" + username + "' added successfully.");
    }
    public void removeAdmin() {
        System.out.println("\n--- Remove Administrator ---");
        System.out.print("Enter Username to remove: ");
        String username = in.nextLine().trim();

        if (username.equalsIgnoreCase("admin")) {
            System.out.println(" The root account 'admin' cannot be deleted.");
            return;
        }
        if (admins.containsKey(username)) {
            admins.remove(username);
            saveData();
            System.out.println("Admin '" + username + "' removed successfully.");
        } else {
            System.out.println(" Administrator not found.");
        }
    }
    public void showAdmins() {
        System.out.println("\n--- List of Administrators ---");
        for (String userName : admins.keySet()) {
            System.out.println(" - " + userName);
        }
    }
    public void showBuses() {
        if (busList.isEmpty())
            System.out.println("No buses available.");
        else{
            for (Bus b : busList)
                b.details();
        }
    }
    public void bookTicket() {
        System.out.println("--- ACTIVE BUSES ---");
        boolean foundActive = false;
        for (Bus b : busList) {
            if (!isExpired(b.getDepartureTime())) {
                b.details();
                foundActive = true;
            }
        }
        if (!foundActive) {
            System.out.println("No upcoming buses available for booking.");
            return;
        }

        System.out.print("Enter Bus ID to book: ");
        String bid = in.nextLine();
        Bus selectedBus = null;
        for (Bus b : busList)
            if (b.getBusId().equalsIgnoreCase(bid) && !isExpired(b.getDepartureTime()))
                selectedBus = b;

        if (selectedBus == null || selectedBus.getAvailableSeatsCount() == 0) {
            System.out.println("Bus not available!");
            return;
        }

        selectedBus.displaySeatMap();
        System.out.print("Select Seat Number: ");
        int seat = in.nextInt();
        in.nextLine();

        if (!selectedBus.isSeatAvailable(seat)) {
            System.out.println("Seat already taken!");
            return;
        }
        double fare = selectedBus.getDistance() * selectedBus.getCurrentPricePerKm();
        System.out.println("Total Fare: " + fare + " ETB");
        System.out.println("Payment Method: 1. TeleBirr 2. M-Pesa 3. Bank");
        int payChoice = in.nextInt();
        in.nextLine();

        boolean success = false;
        if (payChoice == 1) {
            System.out.print("Enter your TeleBirr Phone Number: ");
            String phone = in.nextLine();
            System.out.print("Enter password to confirm cancellation: ");
            if (!currentUser.getPassword().equals(in.nextLine())) {
                System.out.print("Enter password to confirm : ");
                System.out.println(" Wrong password.");
                return;
            }
            success = teleBirrPayment(fare, phone);
        }else if (payChoice == 2) {
            System.out.print("Enter your safaricom Phone Number: ");
            String phone = in.nextLine();
            System.out.print("Enter password to confirm: ");
            if (!currentUser.getPassword().equals(in.nextLine())) {
                System.out.println(" Wrong password.");
                return;
            }
            success = mPesaPayment(fare, phone);
        }else if (payChoice == 3) {
            System.out.print("Enter Account No: ");
              String acc = in.nextLine();
            success = bankPayment(fare, acc);
        }

        if (success) {
            selectedBus.bookSeat(seat);
            Person p = new Person(currentUser.getFullName(), currentUser.getUsername(), currentUser.getPhoneNumber());
            Tickets t = new Tickets(selectedBus, p, seat);
            ticketList.add(t);
            saveData();
            System.out.println("Booking Confirmed!");
            t.details();
        }
    }
    public void cancelTicket() {
        System.out.print("Enter Ticket ID to cancel: ");
        try {
            int tid = Integer.parseInt(in.nextLine());
            Tickets target = null;

            for (Tickets t : ticketList) {
                if (t.getTicketId() == tid) {
                    target = t;
                    break;
                }
            }
            if (isExpired(target.getBus().getDepartureTime())) {
                System.out.println("Cancellation Failed." +
                        " This bus has already departed. Tickets are non-refundable after departure.");
                return;
            }

            System.out.print("Enter password to confirm cancellation: ");
            if (!currentUser.getPassword().equals(in.nextLine())) {
                System.out.println("Unauthorized cancellation.");
                return;
            }
            if (target != null) {
                // Free the seat on the bus
                target.getBus().cancelSeat(target.getSeatNumber());

                // Logic for Refund
                double refund = 0.9 * (target.getBus().getDistance() * target.getBus().getCurrentPricePerKm());
                System.out.printf("Ticket Cancelled. Refund of %.2f ETB processed to %s%n", refund, currentUser.getPhoneNumber());

                ticketList.remove(target);
                saveData();
            } else {
                System.out.println("Ticket not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid ID format.");
        }
    }
    public void addBus() {
        System.out.println("Bus ID:");
        String id = in.nextLine();

        System.out.println("Bus Name:");
        String busName = in.nextLine();
        System.out.println("Total Seats:");
        int totalSeats = in.nextInt();
        in.nextLine();

        System.out.println("From:");
        String source = in.nextLine();

        System.out.println("To");
        String destination = in.nextLine();

        System.out.println(" Departure Time: ");
        String departureTime = in.nextLine();

        System.out.println(" Distance  ");
        double distance = in.nextDouble();
        in.nextLine() ;

        Bus b = new Bus(id, busName, totalSeats ,source, destination, departureTime, distance);
        busList.add(b) ;
        saveData() ;
        System.out.println(" --------- Bus Added Successfully ---------!! ");
    }
    public void showMyTickets() {
        boolean found = false;
        for (Tickets t : ticketList) {
            // Check if ticket belongs to currentUser by comparing username (used as Person ID in bookTicket)
            if (t.toFileString().contains(currentUser.getUsername())) {
                t.details();
                found = true;
            }
        }
        if (!found) System.out.println("You have no booked tickets.");
    }
    public void showAllTickets() {
        if (ticketList.isEmpty())
            System.out.println("No bookings yet.");
        for (Tickets t : ticketList)
            t.details();
    }


    @Override
    public boolean teleBirrPayment(double amount, String phone) {
        if (!currentUser.getPhoneNumber().equals(phone)) {
            System.out.println("[TeleBirr] Payment Declined: Phone number does not match registered account.");
            return false;
        }
        System.out.println("[TeleBirr] Payment Approved: " + amount + " ETB");
        return true;
    }
    @Override
    public boolean mPesaPayment(double amount, String phone) {
        if (!currentUser.getPhoneNumber().equals(phone)) {
            System.out.println("[M-Pesa] Payment Declined: Phone number does not match registered account.");
            return false;
        }
        System.out.println("[M-Pesa] Payment Approved: " + amount + " ETB");
        return true;
    }
    @Override
    public boolean bankPayment(double amount, String acc) {
        System.out.println("[Bank] Payment of " + amount + " successful from account " + acc);
        return true;
    }
}
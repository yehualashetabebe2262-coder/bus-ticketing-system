public class Tickets {
    private int ticketId;
    private Bus bus;
    private Person passenger;
    private int seatNumber;
    private double finalFare;

    // constructor for new bookings
    public Tickets(Bus bus, Person passenger, int seatNumber) {
        this.ticketId = IdGenerator.getNextTicketId();
        this.bus = bus;
        this.passenger = passenger;
        this.seatNumber = seatNumber;
        this.finalFare = bus.calculateTotalFare();
    }

    // Constructor for loading from file
    public Tickets(int ticketId, Bus bus, Person passenger, int seatNumber, double finalFare) {
        this.ticketId = ticketId;
        this.bus = bus;
        this.passenger = passenger;
        this.seatNumber = seatNumber;
        this.finalFare = finalFare;
    }

    public int getTicketId() { return ticketId; }
    public Bus getBus() { return bus; }
    public Person getPassenger() { return passenger; }
    public int getSeatNumber() { return seatNumber; }

    public String toFileString() {
        return ticketId + "," + passenger.getName() + "," + passenger.getId() + "," +
                passenger.getPhoneNumber() + "," + bus.getBusId() + "," + seatNumber + "," + finalFare;
    }

    public static Tickets fromFileString(String line, java.util.List<Bus> busList) {
        try {
            String[] data = line.split(",");
            int tid = Integer.parseInt(data[0]);
            String pName = data[1];
            String pId = data[2];
            String pPhone = data[3];
            String bId = data[4];
            int seat = Integer.parseInt(data[5]);
            double fare = Double.parseDouble(data[6]);

            Bus foundBus = null;
            for (Bus b : busList) {
                if (b.getBusId().equals(bId)) {
                    foundBus = b;
                    break;
                }
            }
            if (foundBus == null) return null;

            return new Tickets(tid, foundBus, new Person(pName, pId, pPhone), seat, fare);
        } catch (Exception e) { return null; }
    }
    public void details() {
        System.out.println("==================================");
        System.out.printf("          TICKET DETAIL%n" );
        System.out.println("==================================");
        System.out.println("Ticket Id:             " +ticketId);
        System.out.println("---------- Passenger details ------ " );
        System.out.println("Passenger name:        " +passenger.getName());
        System.out.println("Passenger Id:           " +passenger.getId());
        System.out.println("----------- Bus Details --------------");
        System.out.println("Bus Id:               " + bus.getBusId());
        System.out.println("Source:               "+bus.getSource());
        System.out.println("Destination :         " +bus.getDestination());
        System.out.println("Departure Time:       " + bus.getDepartureTime());
        System.out.println( "Distance :          " + bus.getDistance()+ " km");
        System.out.println(" -------------------------------");
        System.out.println( "Total Amount payed is :      " + finalFare+" ETB" );
        System.out.println(" ==================================");
    }


}

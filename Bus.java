
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class Bus {
    private String busId;
    private String busName;
    private int totalSeats;
    private boolean[] seats; // true if occupied
    private String source;
    private String destination;
    private String departureTime; // Format: "yyyy-MM-dd HH:mm"
    private double distance;
    private double basePricePerKm = 10.0;

    public Bus(String busId, String busName, int totalSeats, String source, String destination, String departureTime, double distance) {
        this.busId = busId;
        this.busName = busName;
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats];
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.distance = distance;
    }

    // Getters
    public String getBusId() { return busId; }
    public String getBusName() { return busName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public double getDistance() { return distance; }


    public int getAvailableSeatsCount() {
        int count = 0;
        for (boolean s : seats) if (!s) count++;
        return count;
    }

    public boolean isSeatAvailable(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats)
            return false;
        return !seats[seatNumber - 1];
    }

    public void bookSeat(int seatNumber) {
        if (seatNumber >= 1 && seatNumber <= totalSeats)
            seats[seatNumber - 1] = true;
    }

    public void cancelSeat(int seatNumber) {
        if (seatNumber >= 1 && seatNumber <= totalSeats)
            seats[seatNumber - 1] = false;
    }

    /**
     * Dynamic Pricing Logic based on occupancy
     */
    public double getCurrentPricePerKm() {
        double currentPrice = basePricePerKm;
        double occupancyRate = (double) (totalSeats - getAvailableSeatsCount()) / totalSeats;

        if (occupancyRate > 0.8) {
            currentPrice *= 1.25; // 25% surge
        } else if (occupancyRate > 0.5) {
            currentPrice *= 1.10; // 10% surge
        }
        return currentPrice;
    }

    public double calculateTotalFare() {return distance * getCurrentPricePerKm();}

    public void displaySeatMap() {
        System.out.println("--- SEAT SELECTION ---");
        System.out.println("[O] shows Booked sets | [Number] shows Availability");
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i])
                System.out.print("[O]  ");
            else
                System.out.printf("[%d] ", i + 1);

            // Print 4 seats per row
            if ((i + 1) % 4 == 0)
                System.out.println();
        }
        System.out.println();
    }



    public void details() {
        System.out.println("====================================");
        System.out.println("BUS ID:   "+ busId + " NAME:   "+ busName);
        System.out.println("ROUTE:   "  + source + " ->" + destination);
        System.out.println("DEPARTURE:      " + departureTime);
        System.out.println("AVAILABILITY:   " +getAvailableSeatsCount() + " seats"+ totalSeats);
        System.out.println("CURRENT FARE: ETB "+ calculateTotalFare());
        System.out.println("====================================");
    }
    public String toFileString() {
        StringBuilder seatStr = new StringBuilder();
        for (boolean s : seats) seatStr.append(s ? "1" : "0");
        return busId + "," + busName + "," + totalSeats + "," + source + "," + destination + "," + departureTime + "," + distance + "," + seatStr.toString();
    }

    public static Bus fromFileString(String line) {
        try {
            String[] data = line.split(",");
            Bus b = new Bus(data[0], data[1], Integer.parseInt(data[2]), data[3], data[4], data[5], Double.parseDouble(data[6]));
            if (data.length > 7) {
                String seatMap = data[7];
                for (int i = 0; i < Math.min(seatMap.length(), b.totalSeats); i++) {
                    if (seatMap.charAt(i) == '1')
                        b.bookSeat(i + 1);
                }
            }
            return b;
        } catch (Exception e) {
            return null;
        }
    }
}
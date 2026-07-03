import java.io.*;

public class IdGenerator {
    private static int ticketCounter;
    private static final String FILE = "Ticketcounter.txt";

    static {
        ticketCounter = loadTicketCounter();
    }

    public static int loadTicketCounter() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE))) {
            String line = reader.readLine() ;
            if(line == null || line.trim().isEmpty())
                return 1000 ;

            return Integer.parseInt(line.trim());
        } catch (IOException e) {
            return 1000;
        }
    }
    public static void saveTicketCounter() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE))) {
            writer.write(String.valueOf(ticketCounter));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int getNextTicketId() {
        ticketCounter++;
        saveTicketCounter();
        return ticketCounter;
    }

}

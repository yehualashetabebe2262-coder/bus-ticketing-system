import java.io.*;
import java.util.*;

public class FileManager {
    public List<String> readFromFile(String fileName) {
        List<String> lines = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {return lines;}

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {

                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + fileName + " - " + e.getMessage());
        }
        return lines;
    }
    public void writeAll(String fileName, List<String> dataList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String line : dataList) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + fileName + " - " + e.getMessage());
        }
    }
}
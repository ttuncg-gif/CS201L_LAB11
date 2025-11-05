import java.io.*;
import java.time.LocalTime;
import java.util.*;

public class Zoo {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();
        String inputFile = "animals.txt";
        String errorFile = "error.txt";
        String reportFile = "zoo_report.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             PrintWriter errorWriter = new PrintWriter(new FileWriter(errorFile));
             PrintWriter reportWriter = new PrintWriter(new FileWriter(reportFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3) continue;

                String type = parts[0].trim();
                String name = parts[1].trim();
                String dob = parts[2].trim();

                if (!isValidAnimal(type)) {
                    errorWriter.println("Error: " + line + ". Animal entered was invalid — " + type);
                    continue;
                }

                if (!isValidDate(dob)) {
                    errorWriter.println("Error: " + line + ". The date value is invalid — " + dob);
                    continue;
                }

                Animal a = createAnimal(type, name, dob);
                if (a != null)
                    animals.add(a);
            }

            // Write output to report file
            reportWriter.println("The current time is: " + LocalTime.now().withNano(0));
            reportWriter.printf("%-10s %-10s %-15s %-6s %-8s %-15s%n",
                    "NAME", "TYPE", "DATE OF BIRTH", "AGE", "SLEEP", "SOUND");

            for (Animal a : animals) {
                reportWriter.print(a.toString() + " ");
                a.sleep(); reportWriter.print(" ");
                a.makeSound(); reportWriter.println();
            }

            reportWriter.println("\nCheck 'error.txt' for any invalid entries.");

            System.out.println("Report saved to " + reportFile);
            System.out.println("Errors (if any) saved to " + errorFile);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static boolean isValidAnimal(String type) {
        return type.equalsIgnoreCase("Lion") ||
               type.equalsIgnoreCase("Monkey") ||
               type.equalsIgnoreCase("Elephant");
    }

    public static boolean isValidDate(String dob) {
        try {
            String[] parts = dob.split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);
            return (year >= 2000 && year <= 2025) && (month >= 1 && month <= 12) && (day >= 1 && day <= 31);
        } catch (Exception e) {
            return false;
        }
    }

    public static Animal createAnimal(String type, String name, String dob) {
        switch (type.toLowerCase()) {
            case "lion": return new Lion(name, dob);
            case "monkey": return new Monkey(name, dob);
            case "elephant": return new Elephant(name, dob);
            default: return null;
        }
    }
}

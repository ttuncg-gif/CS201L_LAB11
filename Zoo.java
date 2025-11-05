import java.io.*;
import java.time.LocalTime;
import java.util.*;

public class Zoo {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();
        String inputFile = "animals.txt";
        String errorFile = "error.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
                PrintWriter errorWriter = new PrintWriter(new FileWriter(errorFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3)
                    continue;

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

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        System.out.println("The current time is: " + LocalTime.now().withNano(0));
        System.out.printf("%-10s %-10s %-15s %-6s %-8s %-15s%n", "NAME", "TYPE", "DATE OF BIRTH", "AGE", "SLEEP",
                "SOUND");

        for (Animal a : animals) {
            System.out.print(a.toString());
            System.out.print(" ");
            a.sleep();
            System.out.print(" ");
            a.makeSound();
            System.out.println();
        }

        System.out.println("\nCheck 'error.txt' for any invalid entries.");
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
            case "lion":
                return new Lion(name, dob);
            case "monkey":
                return new monkey(name, dob);
            case "elephant":
                return new Elephant(name, dob);
            default:
                return null;
        }
    }
}

public class Elephant extends Animal {
    public Elephant(String name, String dateOfBirth) {
        super(name, dateOfBirth);
    }

    @Override
    public void makeSound() {
        System.out.print("Snorts & Barks");
    }

    @Override
    public String toString() {
        return String.format("%-10s %-10s %-15s %-6.2f ", name, "Elephant", dateOfBirth, age);
    }
}

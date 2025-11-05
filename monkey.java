public class monkey extends Animal {
    public monkey(String name, String dateOfBirth) {
        super(name, dateOfBirth);
    }

    @Override
    public void makeSound() {
        System.out.print("oooh ahhh oooh!!");
    }

    @Override
    public String toString() {
        return String.format("%-10s %-10s %-15s %-6.2f ", name, "Monkey", dateOfBirth, age);
    }
}

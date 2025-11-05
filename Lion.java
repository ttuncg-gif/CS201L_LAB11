import java.time.LocalTime;

public class Lion extends Animal {
    public Lion(String name, String dateOfBirth) {
        super(name, dateOfBirth);
    }

    @Override
    public void sleep() {
        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        if ((hour >= 17 && hour < 19) || (hour >= 22 || hour < 3))
            System.out.print("awake (hunting)");
        else
            super.sleep();
    }

    @Override
    public void makeSound() {
        System.out.print("ROARS!!");
    }

    @Override
    public String toString() {
        return String.format("%-10s %-10s %-15s %-6.2f ", name, "Lion", dateOfBirth, age);
    }
}

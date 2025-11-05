import java.time.LocalDate;
import java.time.Period;
import java.time.LocalTime;

public abstract class Animal {
    protected String name;
    protected String dateOfBirth;
    protected double age;

    public Animal() {
    }

    public Animal(String name, String dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        setAge();
    }

    public String getName() {
        return name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public double getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setAge() {
        try {
            LocalDate dob = LocalDate.parse(dateOfBirth);
            LocalDate now = LocalDate.now();
            Period diff = Period.between(dob, now);
            this.age = diff.getYears() + (diff.getMonths() / 12.0);
        } catch (Exception e) {
            this.age = 0;
        }
    }

    public void sleep() {
        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        if (hour >= 22 || hour < 5)
            System.out.print("asleep");
        else
            System.out.print("awake");
    }

    public abstract void makeSound();

    public abstract String toString();
}

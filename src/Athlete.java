import java.util.Objects;

public abstract class Athlete {
    private String name;
    private int age;
    private Sport sport;

    public Athlete(String name, int age, Sport sport) {
        this.name = name;
        setAge(age);
        this.sport = sport;
    }

    // every subclass has its own version
    public abstract String getLevel();
    public abstract int getWeeklyHours();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.age = age;
    }

    public Sport getSport() { return sport; }
    public void setSport(Sport sport) { this.sport = sport; }

    @Override
    public String toString() {
        return name + " (" + age + " yrs, " + sport.getName() + ", "
                + getLevel() + ", " + getWeeklyHours() + " h/week)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Athlete other = (Athlete) o;
        return age == other.age && Objects.equals(name, other.name)
                && Objects.equals(sport, other.sport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, sport);
    }
}

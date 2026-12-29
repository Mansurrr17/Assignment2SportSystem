import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class SportsClub {
    private String name;
    private Sport sport;
    private ArrayList<Athlete> athletes = new ArrayList<>();

    public SportsClub(String name, Sport sport) {
        this.name = name;
        this.sport = sport;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Sport getSport() { return sport; }
    public void setSport(Sport sport) { this.sport = sport; }

    // returns a copy, so the list cannot be changed from outside
    public ArrayList<Athlete> getAthletes() { return new ArrayList<>(athletes); }

    public void addAthlete(Athlete athlete) {
        athletes.add(athlete);
    }

    // searching
    public Athlete findAthlete(String athleteName) {
        for (Athlete a : athletes) {
            if (a.getName().equalsIgnoreCase(athleteName)) {
                return a;
            }
        }
        return null;
    }

    // filtering
    public ArrayList<Athlete> filterByMinAge(int minAge) {
        ArrayList<Athlete> result = new ArrayList<>();
        for (Athlete a : athletes) {
            if (a.getAge() >= minAge) {
                result.add(a);
            }
        }
        return result;
    }

    // sorting
    public void sortByAge() {
        athletes.sort(Comparator.comparing(Athlete::getAge));
    }

    public void sortByName() {
        athletes.sort(Comparator.comparing(Athlete::getName));
    }

    public void compareClub(SportsClub other) {
        if (athletes.size() > other.athletes.size()) {
            System.out.println(name + " has more athletes.");
        } else if (athletes.size() < other.athletes.size()) {
            System.out.println(other.name + " has more athletes.");
        } else {
            System.out.println("Both clubs have the same number of athletes.");
        }
    }

    public void displayInfo() {
        System.out.println(this);
        for (Athlete a : athletes) {
            System.out.println("- " + a);
        }
    }

    @Override
    public String toString() {
        return "Club: " + name + ", sport: " + sport.getName()
                + ", athletes: " + athletes.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SportsClub other = (SportsClub) o;
        return Objects.equals(name, other.name) && Objects.equals(sport, other.sport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, sport);
    }
}

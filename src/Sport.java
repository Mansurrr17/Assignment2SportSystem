import java.util.Objects;

public class Sport {
    private String name;
    private String type;
    private int duration;

    public Sport(String name, String type, int duration) {
        this.name = name;
        this.type = type;
        setDuration(duration);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.duration = duration;
    }

    @Override
    public String toString() {
        return name + " (" + type + ", " + duration + " minutes)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sport other = (Sport) o;
        return Objects.equals(name, other.name) && Objects.equals(type, other.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}

public class AmateurAthlete extends Athlete {
    public AmateurAthlete(String name, int age, Sport sport) {
        super(name, age, sport);
    }

    @Override
    public String getLevel() { return "Amateur"; }

    // amateurs train 4 sessions a week
    @Override
    public int getWeeklyHours() { return getSport().getDuration() * 4 / 60; }
}


public class ProfessionalAthlete extends Athlete {
    private int salary;

    public ProfessionalAthlete(String name, int age, Sport sport, int salary) {
        super(name, age, sport);
        this.salary = salary;
    }

    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    @Override
    public String getLevel() { return "Professional"; }

    // professionals train 10 sessions a week
    @Override
    public int getWeeklyHours() { return getSport().getDuration() * 10 / 60; }
}

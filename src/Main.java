public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", "Team", 90);
        Sport basketball = new Sport("Basketball", "Team", 60);

        SportsClub club1 = new SportsClub("Astana FC", football);
        SportsClub club2 = new SportsClub("Basketball Stars", basketball);

        club1.addAthlete(new ProfessionalAthlete("Mansur", 22, football, 500000));
        club1.addAthlete(new AmateurAthlete("Alex", 17, football));
        club1.addAthlete(new AmateurAthlete("Timur", 19, football));
        club2.addAthlete(new ProfessionalAthlete("John", 25, basketball, 400000));
        club2.addAthlete(new AmateurAthlete("David", 18, basketball));

        System.out.println("=== All clubs ===");
        club1.displayInfo();
        club2.displayInfo();

        System.out.println("\n=== Search ===");
        System.out.println(club1.findAthlete("alex"));

        System.out.println("\n=== Filter: 18+ ===");
        for (Athlete a : club1.filterByMinAge(18)) {
            System.out.println(a);
        }

        System.out.println("\n=== Sorted by age ===");
        club1.sortByAge();
        club1.displayInfo();

        System.out.println("\n=== Sorted by name ===");
        club1.sortByName();
        club1.displayInfo();

        System.out.println("\n=== Club comparison ===");
        club1.compareClub(club2);

        System.out.println("\n=== equals / hashCode ===");
        Athlete a = new AmateurAthlete("Alex", 17, football);
        Athlete b = new AmateurAthlete("Alex", 17, football);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
    }
}


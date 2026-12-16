public class Main {
    public static void main(String[] args) {
        PetriDish d = new PetriDish("Dish A", 12);

        d.add(new Microbe("Alikhan", "E.coli", 95, 1.0));
        d.add(new Microbe("Bob", "E.coli", 70, 1.5));
        d.add(new Microbe("Alex", "Bacillus", 60, 2.0));
        d.add(new Microbe("Tom", "Bacillus", 10, 5.0));
        d.add(new Microbe("Tiny", "E.coli"));

        Microbe m = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input: " + m);

        for (int i = 0; i < 8; i++) {
            if (i == 1) {
                d.feedAll(20);
            }

            System.out.println("\nNew microbes: " + d.tick());
            d.printReport();
            System.out.println("Removed: " + d.removeDead());
        }

        System.out.println(d);
        System.out.println("Strongest: " + d.strongest());
        System.out.println("Average energy: " + d.averageEnergy());
    }
}

public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe a = new Microbe("Bob", "E.coli", 60, 1.5);

        check("constructor", a.getEnergy() == 60);

        a.eat(10);
        check("eat", a.getEnergy() == 70);
        check("metabolism", a.metabolism() == 5);

        Microbe b = new Microbe("Alex", "E.coli", 80, 1.0);
        check("can divide at 80", b.canDivide());

        Microbe c = b.divide();
        check("division", c != null && c.getEnergy() == 40 && b.getEnergy() == 40);

        a.eat(Integer.MAX_VALUE);
        check("maximum energy", a.getEnergy() == 100);

        Microbe z = new Microbe("Zero", "E.coli", 0, 1.0);
        check("alive at zero initially", z.isAlive());

        z.live();
        check("death", !z.isAlive() && z.getEnergy() == 0);

        Microbe m = new Microbe("", null, -1, 20);

        check("invalid name", m.getName().equals("microbe"));
        check("invalid species", m.getSpecies().equals("unknown"));
        check("invalid energy", m.getEnergy() == 50);
        check("invalid size", m.getSize() == 1.0);
        check("invalid setter", !m.setSize(Double.NaN) && m.getSize() == 1.0);

        PetriDish d = new PetriDish("Test", 3);

        d.add(a);
        d.add(z);
        d.add(b);

        check("full dish", !d.add(c));
        check("invalid index", d.get(-1) == null);
        check("remove dead", d.removeDead() == 1 && d.get(1) == b);
        check("tick", d.tick() == 1 && d.getTickNumber() == 1);

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
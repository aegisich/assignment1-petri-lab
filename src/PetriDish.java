public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity >= 1 && capacity <= 100) {
            slots = new Microbe[capacity];
        } else {
            slots = new Microbe[10];
        }

        count = 0;
        tickNumber = 0;
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }

        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }

        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        for (int i = 0; i < before; i++) {
            Microbe m = slots[i].divide();

            if (m != null) {
                add(m);
            }
        }

        return count - before;
    }

    public int countAlive() {
        int n = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                n++;
            }
        }

        return n;
    }

    public Microbe strongest() {
        Microbe m = null;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (m == null || slots[i].getEnergy() > m.getEnergy()) {
                    m = slots[i];
                }
            }
        }

        return m;
    }

    public double averageEnergy() {
        int sum = 0;
        int n = countAlive();

        if (n == 0) {
            return 0.0;
        }

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
            }
        }

        return (double) sum / n;
    }

    public int removeDead() {
        int n = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[n] = slots[i];
                n++;
            }
        }

        for (int i = n; i < count; i++) {
            slots[i] = null;
        }

        int removed = count - n;
        count = n;

        return removed;
    }

    public void printReport() {
        System.out.println(label + " tick " + tickNumber + " alive " + countAlive() + " count " + count + " capacity " + getCapacity());

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    public String toString() {
        return label + " " + count + "/" + getCapacity() + " alive " + countAlive() + " average energy " + String.format("%.1f", averageEnergy());
    }
}
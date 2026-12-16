import java.util.Locale;

public class PetriDish {
    private static final int MIN_CAPACITY = 1;
    private static final int MAX_CAPACITY = 100;
    private static final int DEFAULT_CAPACITY = 10;

    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;
        int validCapacity = (capacity >= MIN_CAPACITY && capacity <= MAX_CAPACITY) ? capacity : DEFAULT_CAPACITY;
        this.slots = new Microbe[validCapacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return slots[index];
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            if (slots[i] != null) {
                slots[i].eat(portion);
            }
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            if (slots[i] != null) {
                slots[i].live();
            }
        }

        int addedDaughters = 0;
        for (int i = 0; i < before; i++) {
            if (slots[i] != null) {
                Microbe daughter = slots[i].divide();
                if (daughter != null) {
                    if (add(daughter)) {
                        addedDaughters++;
                    }
                }
            }
        }

        return addedDaughters;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i] != null && slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current != null && current.isAlive()) {
                if (best == null || current.getEnergy() > best.getEnergy()) {
                    best = current;
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int aliveCount = 0;
        long totalEnergy = 0;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current != null && current.isAlive()) {
                totalEnergy += current.getEnergy();
                aliveCount++;
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) totalEnergy / aliveCount;
    }

    public int removeDead() {
        int writeIndex = 0;
        int removed = 0;
        for (int readIndex = 0; readIndex < count; readIndex++) {
            Microbe current = slots[readIndex];
            if (current != null && current.isAlive()) {
                slots[writeIndex] = current;
                writeIndex++;
            } else {
                removed++;
            }
        }
        for (int i = writeIndex; i < count; i++) {
            slots[i] = null;
        }
        count = writeIndex;
        return removed;
    }

    public void printReport() {
        System.out.println(label + " tick " + tickNumber
                + " | " + countAlive() + " alive / " + count + " in dish (capacity " + slots.length + ")");
        for (int i = 0; i < count; i++) {
            if (slots[i] != null) {
                System.out.println("  " + slots[i]);
            }
        }
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}

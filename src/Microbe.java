public class Microbe {
    private static final int MIN_ENERGY = 0;
    private static final int MAX_ENERGY = 100;
    private static final int DEFAULT_ENERGY = 50;
    private static final double MIN_SIZE = 0.5;
    private static final double MAX_SIZE = 10.0;
    private static final double DEFAULT_SIZE = 1.0;
    private static final int DIVIDE_ENERGY_THRESHOLD = 80;

    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    private static boolean isBlankOrNull(String s) {
        return s == null || s.isBlank();
    }

    private static boolean inRange(int x, int min, int max) {
        return x >= min && x <= max;
    }

    private static boolean inRange(double x, double min, double max) {
        return x >= min && x <= max;
    }

    public Microbe(String name, String species, int energy, double size) {
        this.name = isBlankOrNull(name) ? "microbe" : name;
        this.species = isBlankOrNull(species) ? "unknown" : species;
        this.energy = inRange(energy, MIN_ENERGY, MAX_ENERGY) ? energy : DEFAULT_ENERGY;
        this.size = inRange(size, MIN_SIZE, MAX_SIZE) ? size : DEFAULT_SIZE;
        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, DEFAULT_ENERGY, DEFAULT_SIZE);
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public double getSize() {
        return size;
    }

    public int getGeneration() {
        return generation;
    }

    public boolean isAlive() {
        return alive;
    }

    public boolean setName(String name) {
        if (isBlankOrNull(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (!inRange(size, MIN_SIZE, MAX_SIZE)) {
            return false;
        }
        this.size = size;
        return true;
    }

    public boolean eat(int food) {
        if (!alive || food <= 0) {
            return false;
        }
        int allowedGain = MAX_ENERGY - energy;
        if (food >= allowedGain) {
            energy = MAX_ENERGY;
        } else {
            energy += food;
        }
        return true;
    }

    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    public void live() {
        if (!alive) {
            return;
        }
        energy -= metabolism();
        if (energy <= MIN_ENERGY) {
            energy = MIN_ENERGY;
            alive = false;
        }
    }

    public boolean canDivide() {
        return alive && energy >= DIVIDE_ENERGY_THRESHOLD;
    }

    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }
        energy = energy / 2;
        Microbe daughter = new Microbe(name + "-g" + (generation + 1), species, energy, size);
        daughter.generation = generation + 1;
        daughter.alive = true;
        return daughter;
    }

    @Override
    public String toString() {
        String status = alive ? "alive" : "dead";
        return name + " (" + species + ") gen " + generation
                + " energy " + energy + " size " + size + " | " + status;
    }
}

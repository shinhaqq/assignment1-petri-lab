public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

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
        // --- Normal cases ---
        Microbe m1 = new Microbe("Boba", "E.coli", 90, 1.0);
        check("valid constructor sets fields",
                m1.getName().equals("Boba")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 90
                        && m1.getSize() == 1.0
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        Microbe daughter = m1.divide();
        check("division halves energy and creates next generation",
                daughter != null
                        && m1.getEnergy() == 45
                        && daughter.getEnergy() == 45
                        && daughter.getName().equals("Boba-g2")
                        && daughter.getGeneration() == 2
                        && daughter.getSpecies().equals("E.coli"));

        PetriDish dish = new PetriDish("LabDish", 5);
        dish.add(m1);
        dish.add(daughter);
        check("dish adds microbes and counts alive",
                dish.getCount() == 2 && dish.countAlive() == 2 && dish.getCapacity() == 5);

        Microbe edge = new Microbe("Edge", "Sp1", 0, 0.5);
        check("energy 0 stays alive until first live()",
                edge.getEnergy() == 0 && edge.isAlive() && edge.getSize() == 0.5);

        edge.live();
        check("living with 0 energy sets energy 0 and alive false",
                !edge.isAlive() && edge.getEnergy() == 0);

        Microbe capTest = new Microbe("Cap", "Sp2", 95, 10.0);
        boolean ateHuge = capTest.eat(Integer.MAX_VALUE);
        check("eat caps energy at 100 without overflow",
                ateHuge && capTest.getEnergy() == 100);

        PetriDish capEdgeDish = new PetriDish("EdgeCap", 1);
        capEdgeDish.add(new Microbe("First", "Sp1", 90, 1.0));
        boolean secondAdded = capEdgeDish.add(new Microbe("Second", "Sp1", 50, 1.0));
        check("adding to dish at exact capacity returns false", !secondAdded && capEdgeDish.getCount() == 1);

        Microbe bad = new Microbe("   ", "", 500, -5.0);
        check("invalid constructor inputs fall back to defaults",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);

        check("setName rejects null and blank",
                !bad.setName(null) && !bad.setName("   ") && bad.getName().equals("microbe"));

        check("setSize rejects out-of-range and Double.NaN",
                !bad.setSize(0.49) && !bad.setSize(10.1) && !bad.setSize(Double.NaN) && bad.getSize() == 1.0);

        check("eat rejects negative/zero food and dead microbe",
                !bad.eat(0) && !bad.eat(-10) && !edge.eat(20));

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish label and capacity use defaults",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && badDish.get(99) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}

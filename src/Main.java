public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe invalidMicrobe = new Microbe("   ", "E.coli", 500, -3.0);
        System.out.println("Invalid input microbe: " + invalidMicrobe);
        dish.add(invalidMicrobe);

        Microbe m1 = new Microbe("Malik", "E.coli", 75, 1.0);
        Microbe m2 = new Microbe("Bekarys", "E.coli", 85, 1.5);
        Microbe m3 = new Microbe("Bekzat", "B.subtilis", 60, 3.0);
        Microbe m4 = new Microbe("Ernur", "B.subtilis", 50, 0.5);
        Microbe m5 = new Microbe("Azat", "E.coli", 40, 2.0);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        System.out.println("\n--- Initial State ---");
        dish.printReport();

        for (int t = 1; t <= 9; t++) {
            if (t == 1 || t == 2) {
                dish.feedAll(25);
            } else if (t == 4) {
                dish.feedAll(10);
            }

            int daughtersAdded = dish.tick();
            int removedDead = dish.removeDead();
            System.out.println("\n[Tick " + dish.getTickNumber()
                    + " | daughters added: " + daughtersAdded
                    + " | removed dead: " + removedDead + "]");
            dish.printReport();
        }

        System.out.println("\n--- Final Summary ---");
        System.out.println(dish);
        Microbe strongest = dish.strongest();
        System.out.println("Strongest: " + (strongest != null ? strongest : "none"));
        System.out.printf("Average energy: %.2f%n", dish.averageEnergy());
    }
}

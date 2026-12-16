public class Main {
    public static void main(String[] args) {
        Microbe invalidMicrobe = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input -> " + invalidMicrobe);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe m1 = new Microbe("Khamit", "E.coli", 85, 1.0);
        Microbe m2 = new Microbe("Alpha", "E.coli", 60, 1.5);
        Microbe m3 = new Microbe("Beta", "Bacillus", 70, 2.0);
        Microbe m4 = new Microbe("Gamma", "Bacillus", 45, 3.0);
        Microbe m5 = new Microbe("Tiny", "Coccus", 90, 0.5);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 9; t++) {
            if (t <= 2) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            System.out.println("--- After tick " + t + " (newborn: " + born + ") ---");
            dish.printReport();

            if (t == 7) {
                int cleaned = dish.removeDead();
                System.out.println("Cleaned dead microbes: " + cleaned);
            }
            System.out.println();
        }

        System.out.println("=== FINAL SUMMARY ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}

public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases (4)
        Microbe m1 = new Microbe("Bob", "E.coli", 60, 1.5);
        check("normal constructor sets fields",
                m1.getName().equals("Bob") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        m1.eat(25);
        check("eat increases energy", m1.getEnergy() == 85);

        Microbe d1 = m1.divide();
        check("divide splits energy and creates daughter",
                d1 != null && m1.getEnergy() == 42 && d1.getEnergy() == 42
                        && d1.getName().equals("Bob-g2") && d1.getGeneration() == 2);

        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(m1);
        dish.add(d1);
        check("dish count and averageEnergy work",
                dish.getCount() == 2 && Math.abs(dish.averageEnergy() - 42.0) < 0.001);

        // Boundary cases (4)
        Microbe zeroEnergy = new Microbe("Zero", "Bacillus", 0, 0.5);
        check("boundary energy 0 and size 0.5 are valid and alive",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.getSize() == 0.5 && zeroEnergy.isAlive());

        zeroEnergy.live();
        check("first live() with 0 energy kills microbe",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe maxCap = new Microbe("Max", "E.coli", 90, 10.0);
        maxCap.eat(Integer.MAX_VALUE);
        check("eat caps at 100 without int overflow", maxCap.getEnergy() == 100);

        Microbe edgeDivide = new Microbe("Edge", "E.coli", 79, 1.0);
        boolean before80 = edgeDivide.canDivide();
        edgeDivide.eat(1);
        boolean at80 = edgeDivide.canDivide();
        check("canDivide boundary at 79 vs 80", !before80 && at80);

        // Invalid cases (4)
        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor values fall back to defaults",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("setName rejects blank and keeps old name",
                !bad.setName("  ") && bad.getName().equals("microbe"));

        check("setSize rejects out of range and NaN",
                !bad.setSize(0.49) && !bad.setSize(10.1) && !bad.setSize(Double.NaN)
                        && bad.getSize() == 1.0);

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish label and capacity fall back to defaults",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null));

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}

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
        // Common scenries yeahh
        Microbe m1 = new Microbe("Test1", "idk", 50, 1.5);
        boolean ate = m1.eat(25);
        check("eat adds food properly", ate && m1.getEnergyformic() == 75);
        check("metabolism calculates ceil", m1.metabolism() == 5);

        m1.eat(10); // now 85
        Microbe child = m1.divide();
        check("division works and splits energy",
                child != null && m1.getEnergyformic() == 42 && child.getEnergyformic() == 42 && child.getGeneration() == 2);
        check("daughter name has generation suffix", child.getName().equals("Test1-g2"));

        // Boundary borders unusual moments
        Microbe zero = new Microbe("Zero", "Bacillus", 0, 1.0);
        check("0 energy is still alive initially", zero.isAlive());
        zero.live();
        check("0 energy dies after live()", !zero.isAlive() && zero.getEnergyformic() == 0);

        Microbe exact80 = new Microbe("Border", "E.coli", 80, 10.0);
        check("canDivide is true at 80 energy", exact80.canDivide());

        Microbe Maxis = new Microbe("Full", "E.coli", 95, 1.0);
        Maxis.eat(20);
        check("energy cannot go over 100", maxCap.getEnergyformic() == 100);

        // Incorrect ones
        Microbe wrong = new Microbe("", null, 150, -5.0);
        check("wrong constructor values use defaults",
                wrong.getName().equals("microbe")
                        && wrong.getSpecies().equals("unknown")
                        && wrong.getEnergyformic() == 50
                        && wrong.getSize() == 1.0);

        check("setName ignores spaces", !wrong.setName("   ") && wrong.getName().equals("microbe"));
        check("setSize ignores NaN and big numbers",
                !wrong.setSize(Double.NaN) && !wrong.setSize(15.0) && wrong.getSize() == 1.0);
        check("huge food value does not overflow", maxCap.eat(2000000000) && maxCap.getEnergyformic() == 100);

        // Checking the Patrick
        PetriDish dish = new PetriDish("   ", -5);
        check("invalid dish gets default values", dish.getLabel().equals("dish") && dish.getCapacity() == 10);

        dish.add(new Microbe("Parent", "idk", 90, 1.0));
        dish.add(new Microbe("Weak", "idk", 2, 1.0));
        int bornCount = dish.tick();
        check("tick creates 1 child and 1 dies", bornCount == 1 && dish.getCount() == 3 && dish.countAlive() == 2);

        int removedCount = dish.removeDead();
        check("removeDead cleans dead microbe and shifts array",
                removedCount == 1 && dish.getCount() == 2 && dish.get(2) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}

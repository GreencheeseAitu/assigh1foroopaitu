public class Main {
    public static void main(String[] args) {
        Microbe broken = new Microbe(" ", " ", -50, 25.0);
        System.out.println("Created from invalid data: " + broken);
        System.out.println();

        PetriDish labDish = new PetriDish("Lab-1", 15);
        labDish.add(broken);
        labDish.add(new Microbe("Greencheese", "Human", 75, 1.0));
        labDish.add(new Microbe("Tsargrom", "Human", 65, 1.5));
        labDish.add(new Microbe("Psi", "Absolute", 50, 0.5));
        labDish.add(new Microbe("Omicron", "Chtuluhar", 40, 3.5));
        labDish.add(new Microbe("Jeff", "Skibidi toilet", 60, 2.0));

        labDish.printReport();

        for (int step = 1; step <= 9; step++) {
            if (step <= 2) {
                labDish.feedAll(25);
            }
            int born = labDish.tick();
            int dead = labDish.removeDead();

            labDish.printReport();
            System.out.println("Tick summary -> New: " + born + ", Who dead: " + dead);
            System.out.println();
        }

        System.out.println("Final state: " + labDish);
        System.out.println("Strongest survivor: " + labDish.strongest());
        System.out.println("Average energy: " + labDish.averageEnergy());
    }
}

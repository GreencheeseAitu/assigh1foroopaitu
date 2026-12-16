public class Microbe {
    private String name;
    private final String species;
    private int Energyformic;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int Energyformic, double size) {

        // it looks  kinda egdy but okay. That's part for incorrect data error
        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }

        if (Energyformic >= 0 && Energyformic <= 100) {
            this.Energyformic = Energyformic;
        } else {
            this.Energyformic = 50;
        }

        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
        } else {
            this.size = 1.0;
        }

        this.generation = 1;
        this.alive = true;
        // every new microbe has first gen and alive cuz lmao, dead by birth microbe
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    // segment for receiving data for microbe
    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergyformic() {
        return Energyformic;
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



    // Methods for setting names and sizes, but with checking for no mistakes
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
            return true;
        }
        return false;
    }


    // eato=ing
    public boolean eat(int food) {
        if (!alive || food <= 0) {
            return false;
        }
        if (food > 100 - Energyformic) { // limit
            Energyformic = 100;
        } else {
            Energyformic = Energyformic + food;
        }
        return true;
    }

    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    public void live() {
        if (alive == false) {
            return;
        }
        Energyformic = Energyformic - metabolism();
        if (Energyformic <= 0) {
            Energyformic = 0;
            alive = false;
        }
    }

    public boolean canDivide() {
        if (alive && Energyformic >= 80) {
            return true;
        }
        return false;
    }

    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }
        Energyformic = Energyformic / 2;
        int nextGen = generation + 1;
        String daughterName = name + "-g" + nextGen;

        Microbe daughter = new Microbe(daughterName, species, Energyformic, size);
        daughter.generation = nextGen;
        return daughter;
    }

    @Override
    public String toString() {
        String status = "dead";
        if (alive) {
            status = "alive";
        }
        return " - - - >" + name + " (" + species + ") | gen: " + generation + " | energy: " + Energyformic + " | size: " + size + " | " + status + "< - - -";
    }
}

public class PetriDish {
    // ints, strings and etc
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
            this.slots = new Microbe[capacity];
        } else {
            this.slots = new Microbe[10];
        }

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

    public int tick() { // Main mechanism for Tick Minecraft system
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int daughtersAdded = 0;
        for (int i = 0; i < before; i++) {
            Microbe child = slots[i].divide();
            if (child != null) {
                boolean wasAdded = add(child);
                if (wasAdded) {
                    daughtersAdded++;
                }
            }
        }
        return daughtersAdded;
    }

    public int countAlive() { //br br patapim
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe maxMicrobe = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (maxMicrobe == null) {
                    maxMicrobe = slots[i];
                } else if (slots[i].getEnergyformic() > maxMicrobe.getEnergyformic()) {
                    maxMicrobe = slots[i];
                }
            }
        }
        return maxMicrobe;
    }

    public double averageEnergy() {
        int aliveCount = 0;
        int totalEnergy = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                totalEnergy = totalEnergy + slots[i].getEnergyformic();
                aliveCount++;
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) totalEnergy / aliveCount;
    }

    public int removeDead() {
        int newIndex = 0;
        int removedCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[newIndex] = slots[i];
                newIndex++;
            } else {
                removedCount++;
            }
        }

        for (int i = newIndex; i < count; i++) {
            slots[i] = null;
        }

        count = newIndex;
        return removedCount;
    }

    public void printReport() {
        System.out.println("=== " + label + " | Tick: " + tickNumber + " | Alive: " + countAlive() + "/" + count + " (Max: " + slots.length + ") ===");
        for (int i = 0; i < count; i++) {
            System.out.println("  - " + slots[i]);
        }
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d slots used, %d alive, avg energy: %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}

package animals;

public class Pigeon extends Bird implements AnimalBehavior {
    private String speciesSajeel74777;

    public Pigeon() {
        super();
        this.speciesSajeel74777 = "Unknown";
    }

    public Pigeon(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777, String featherColorSajeel74777, String speciesSajeel74777) {
        super(nameSajeel74777, ageSajeel74777, weightSajeel74777, featherColorSajeel74777);
        this.speciesSajeel74777 = speciesSajeel74777;
    }

    public Pigeon(String nameSajeel74777, String speciesSajeel74777) {
        super(nameSajeel74777, "Grey");
        this.speciesSajeel74777 = speciesSajeel74777;
    }

    public String getSpecies() { return speciesSajeel74777; }
    public void setSpecies(String speciesSajeel74777) { this.speciesSajeel74777 = speciesSajeel74777; }

    @Override
    public void eat() {
        System.out.println(getName() + " (Pigeon) is pecking at breadcrumbs.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " says: Coo! Coo!");
    }

    // Pigeon-specific method
    public void deliverMessageSajeel74777() {
        System.out.println(getName() + " delivers a message!");
    }

    // From AnimalBehavior — MUST override
    @Override
    public void sleepSajeel74777() {
        System.out.println(getName() + " (Pigeon) tucks its head under its wing and sleeps.");
    }

    // From AnimalMove — overriding default
    @Override
    public void moveSajeel74777() {
        System.out.println("Pigeon flies");
    }

    @Override
    public String toString() {
        return "Pigeon{" + super.toString() + ", species='" + speciesSajeel74777 + "'}";
    }
}
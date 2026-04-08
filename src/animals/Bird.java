package animals;

public abstract class Bird extends Animal implements AnimalMove {
    private String featherColorSajeel74777;

    public Bird() {
        super();
        this.featherColorSajeel74777 = "Unknown";
    }

    public Bird(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777, String featherColorSajeel74777) {
        super(nameSajeel74777, ageSajeel74777, weightSajeel74777);
        this.featherColorSajeel74777 = featherColorSajeel74777;
    }

    public Bird(String nameSajeel74777, String featherColorSajeel74777) {
        super(nameSajeel74777);
        this.featherColorSajeel74777 = featherColorSajeel74777;
    }

    public String getFeatherColor() { return featherColorSajeel74777; }
    public void setFeatherColor(String featherColorSajeel74777) { this.featherColorSajeel74777 = featherColorSajeel74777; }

    @Override
    public void eat() {
        System.out.println(getName() + " (Bird) is eating seeds.");
    }

    @Override
    public String toString() {
        return "Bird{" + super.toString() + ", featherColor='" + featherColorSajeel74777 + "'}";
    }
}
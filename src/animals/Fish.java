package animals;

public abstract class Fish extends Animal implements AnimalMove {
    private String waterTypeSajeel74777;

    public Fish() {
        super();
        this.waterTypeSajeel74777 = "Unknown";
    }

    public Fish(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777, String waterTypeSajeel74777) {
        super(nameSajeel74777, ageSajeel74777, weightSajeel74777);
        this.waterTypeSajeel74777 = waterTypeSajeel74777;
    }

    public Fish(String nameSajeel74777, String waterTypeSajeel74777) {
        super(nameSajeel74777);
        this.waterTypeSajeel74777 = waterTypeSajeel74777;
    }

    public String getWaterType() { return waterTypeSajeel74777; }
    public void setWaterType(String waterTypeSajeel74777) { this.waterTypeSajeel74777 = waterTypeSajeel74777; }

    @Override
    public void eat() {
        System.out.println(getName() + " (Fish) is eating plankton.");
    }

    @Override
    public String toString() {
        return "Fish{" + super.toString() + ", waterType='" + waterTypeSajeel74777 + "'}";
    }
}
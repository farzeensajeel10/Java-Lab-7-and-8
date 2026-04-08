package animals;

public abstract class Mammal extends Animal implements AnimalMove {
    private String furColorSajeel74777;

    public Mammal() {
        super();
        this.furColorSajeel74777 = "Unknown";
    }

    public Mammal(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777, String furColorSajeel74777) {
        super(nameSajeel74777, ageSajeel74777, weightSajeel74777);
        this.furColorSajeel74777 = furColorSajeel74777;
    }

    public Mammal(String nameSajeel74777, String furColorSajeel74777) {
        super(nameSajeel74777);
        this.furColorSajeel74777 = furColorSajeel74777;
    }

    public String getFurColor() { return furColorSajeel74777; }
    public void setFurColor(String furColorSajeel74777) { this.furColorSajeel74777 = furColorSajeel74777; }

    @Override
    public void eat() {
        System.out.println(getName() + " (Mammal) is eating.");
    }

    @Override
    public String toString() {
        return "Mammal{" + super.toString() + ", furColor='" + furColorSajeel74777 + "'}";
    }
}
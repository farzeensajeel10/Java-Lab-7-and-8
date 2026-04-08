package animals;

// Animal now implements AnimalName so the static method is tied to the hierarchy
public abstract class Animal implements AnimalName {
    private String nameSajeel74777;
    private int ageSajeel74777;
    private double weightSajeel74777;

    public Animal() {
        this.nameSajeel74777 = "Unknown";
        this.ageSajeel74777 = 0;
        this.weightSajeel74777 = 0.0;
    }

    public Animal(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777) {
        this.nameSajeel74777 = nameSajeel74777;
        this.ageSajeel74777 = ageSajeel74777;
        this.weightSajeel74777 = weightSajeel74777;
    }

    public Animal(String nameSajeel74777) {
        this.nameSajeel74777 = nameSajeel74777;
        this.ageSajeel74777 = 0;
        this.weightSajeel74777 = 0.0;
    }

    public abstract void eat();
    public abstract void getVoice();

    public String getName() { return nameSajeel74777; }
    public void setName(String nameSajeel74777) { this.nameSajeel74777 = nameSajeel74777; }

    public int getAge() { return ageSajeel74777; }
    public void setAge(int ageSajeel74777) { this.ageSajeel74777 = ageSajeel74777; }

    public double getWeight() { return weightSajeel74777; }
    public void setWeight(double weightSajeel74777) { this.weightSajeel74777 = weightSajeel74777; }

    @Override
    public String toString() {
        return "Animal{name='" + nameSajeel74777 + "', age=" + ageSajeel74777 + ", weight=" + weightSajeel74777 + "}";
    }
}
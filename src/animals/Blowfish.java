package animals;

public class Blowfish extends Fish implements AnimalBehavior {
    private boolean isPuffedSajeel74777;

    public Blowfish() {
        super();
        this.isPuffedSajeel74777 = false;
    }

    public Blowfish(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777, String waterTypeSajeel74777, boolean isPuffedSajeel74777) {
        super(nameSajeel74777, ageSajeel74777, weightSajeel74777, waterTypeSajeel74777);
        this.isPuffedSajeel74777 = isPuffedSajeel74777;
    }

    public Blowfish(String nameSajeel74777, String waterTypeSajeel74777) {
        super(nameSajeel74777, waterTypeSajeel74777);
        this.isPuffedSajeel74777 = false;
    }

    public boolean isPuffed() { return isPuffedSajeel74777; }
    public void setPuffed(boolean isPuffedSajeel74777) { this.isPuffedSajeel74777 = isPuffedSajeel74777; }

    @Override
    public void eat() {
        System.out.println(getName() + " (Blowfish) is eating algae.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " makes bubbles: blub blub!");
    }

    // Blowfish-specific method
    public void puffSajeel74777() {
        isPuffedSajeel74777 = true;
        System.out.println(getName() + " puffs up to defend itself!");
    }

    // From AnimalBehavior — MUST override
    @Override
    public void sleepSajeel74777() {
        System.out.println(getName() + " (Blowfish) floats motionlessly and sleeps.");
    }

    // From AnimalMove — overriding default
    @Override
    public void moveSajeel74777() {
        System.out.println("Blowfish swims");
    }

    @Override
    public String toString() {
        return "Blowfish{" + super.toString() + ", isPuffed=" + isPuffedSajeel74777 + "}";
    }
}
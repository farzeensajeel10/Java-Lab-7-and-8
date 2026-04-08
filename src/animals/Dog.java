package animals;

public class Dog extends Mammal implements AnimalBehavior {
    private String breedSajeel74777;

    public Dog() {
        super();
        this.breedSajeel74777 = "Unknown";
    }

    public Dog(String nameSajeel74777, int ageSajeel74777, double weightSajeel74777, String furColorSajeel74777, String breedSajeel74777) {
        super(nameSajeel74777, ageSajeel74777, weightSajeel74777, furColorSajeel74777);
        this.breedSajeel74777 = breedSajeel74777;
    }

    public Dog(String nameSajeel74777, String breedSajeel74777) {
        super(nameSajeel74777, "Brown");
        this.breedSajeel74777 = breedSajeel74777;
    }

    public String getBreed() { return breedSajeel74777; }
    public void setBreed(String breedSajeel74777) { this.breedSajeel74777 = breedSajeel74777; }

    @Override
    public void eat() {
        System.out.println(getName() + " (Dog) is eating dog food.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " says: Woof! Woof!");
    }

    // Dog-specific method
    public void fetchSajeel74777() {
        System.out.println(getName() + " fetches the ball!");
    }

    // From AnimalBehavior — MUST override (normal interface method)
    @Override
    public void sleepSajeel74777() {
        System.out.println(getName() + " (Dog) curls up and sleeps.");
    }

    // From AnimalMove — overriding the default method (optional but done for specificity)
    @Override
    public void moveSajeel74777() {
        System.out.println("Dog runs");
    }

    @Override
    public String toString() {
        return "Dog{" + super.toString() + ", breed='" + breedSajeel74777 + "'}";
    }
}
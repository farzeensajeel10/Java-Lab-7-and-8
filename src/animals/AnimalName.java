package animals;

public interface AnimalName {
    // Static method — called on the interface itself: AnimalName.nameSajeel74777(...)
    // Cannot be overridden. Cannot be inherited by implementing classes.
    static void nameSajeel74777(String nameSajeel74777) {
        System.out.println("Animal name: " + nameSajeel74777);
    }
}
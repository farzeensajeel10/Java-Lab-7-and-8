package animals;

public class Main {
    public static void main(String[] args) {

        // =====================================================
        // EXERCISE 7 - TASK 2: Animal hierarchy
        // =====================================================
        System.out.println("=== EXERCISE 7 - Task 2: Animal Hierarchy ===\n");

        Animal[] animalsSajeel74777 = new Animal[6];
        animalsSajeel74777[0] = new Dog();
        animalsSajeel74777[1] = new Dog("Rex", "Labrador");
        animalsSajeel74777[2] = new Pigeon("Pablo", 3, 0.5, "Grey", "Rock Pigeon");
        animalsSajeel74777[3] = new Pigeon("Freddie", "Racing Pigeon");
        animalsSajeel74777[4] = new Blowfish();
        animalsSajeel74777[5] = new Blowfish("Puff", 2, 1.2, "saltwater", false);

        for (Animal a : animalsSajeel74777) {
            System.out.println(a);
            a.eat();
            a.getVoice();
            System.out.println();
        }

        // =====================================================
        // EXERCISE 8 - TASK 2: Interfaces
        // =====================================================
        System.out.println("=== EXERCISE 8 - Task 2: Interfaces ===\n");

        // --- AnimalBehavior: array of AnimalBehavior references ---
        // sleep() is a normal method — MUST be overridden by Dog, Pigeon, Blowfish
        System.out.println("--- AnimalBehavior: sleepSajeel74777() ---");
        AnimalBehavior[] behaviorsSajeel74777 = new AnimalBehavior[3];
        behaviorsSajeel74777[0] = new Dog("Buddy", "Beagle");
        behaviorsSajeel74777[1] = new Pigeon("Sky", "Homing Pigeon");
        behaviorsSajeel74777[2] = new Blowfish("Balloon", "saltwater");

        for (AnimalBehavior b : behaviorsSajeel74777) {
            b.sleepSajeel74777();
        }

        // --- AnimalMove: foreach on Animal array, call move() ---
        // move() is a default method — CAN be overridden but doesn't have to be
        System.out.println("\n--- AnimalMove: moveSajeel74777() ---");
        for (Animal a : animalsSajeel74777) {
            if (a instanceof AnimalMove) {
                ((AnimalMove) a).moveSajeel74777();
            }
        }

        // --- AnimalName: static method called on the INTERFACE ---
        // Animal implements AnimalName, so AnimalName is part of the hierarchy
        // Static methods CANNOT be overridden — called as AnimalName.nameSajeel74777(...)
        System.out.println("\n--- AnimalName: nameSajeel74777() ---");
        for (Animal a : animalsSajeel74777) {
            AnimalName.nameSajeel74777(a.getName());
        }

        // --- Class-specific methods ---
        System.out.println("\n--- Specific class methods ---");
        ((Dog) animalsSajeel74777[1]).fetchSajeel74777();
        ((Pigeon) animalsSajeel74777[2]).deliverMessageSajeel74777();
        ((Blowfish) animalsSajeel74777[5]).puffSajeel74777();
    }
}
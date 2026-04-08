package animals;

public interface AnimalMove {
    // Default method — classes CAN override it but don't have to
    default void moveSajeel74777() {
        System.out.println(this.getClass().getSimpleName() + " moves in a general way.");
    }
}
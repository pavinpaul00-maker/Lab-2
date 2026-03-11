public class LegoContainerTask {

    static int amountOfBricksSmith = 75;     // odd number between 50 and 100
    static int containerCapacitySmith = 8;   // even number between 5 and 10

    static int fullContainersSmith;
    static int allContainersSmith;
    static int bricksInLastContainerSmith;

    public static void main(String[] args) {

        System.out.println("We have Lego bricks: " + amountOfBricksSmith);
        System.out.println("One container capacity: " + containerCapacitySmith);

        // calculate full containers
        fullContainersSmith = amountOfBricksSmith / containerCapacitySmith;
        System.out.println("Full containers number: " + fullContainersSmith);

        // calculate bricks in last container
        bricksInLastContainerSmith = amountOfBricksSmith % containerCapacitySmith;
        System.out.println("Bricks in not full container: " + bricksInLastContainerSmith);

        // calculate all containers
        if (bricksInLastContainerSmith > 0) {
            allContainersSmith = fullContainersSmith + 1;
        } else {
            allContainersSmith = fullContainersSmith;
        }

        System.out.println("All containers (full and not full): " + allContainersSmith);
    }
}

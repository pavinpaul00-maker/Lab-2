public class EvenOrNotEvenTask {

    // variables on top
    static float randomNumberSmith;
    static int numberIntSmith;
    static int moduloResultSmith;

    public static void main(String[] args) {

        // random number 1-100
        randomNumberSmith = (float)(Math.random() * 100 + 1);
        System.out.println("Program generate random number from 1 to 100.");

        // cast to int
        numberIntSmith = (int) randomNumberSmith;
        System.out.println("Random number is: " + numberIntSmith);

        // modulo check
        moduloResultSmith = numberIntSmith % 2;
        System.out.println("Program check number with modulo 2.");

        if (moduloResultSmith == 0) {
            System.out.println("Number is even.");
        } else {
            System.out.println("Number is odd.");
        }
    }
}

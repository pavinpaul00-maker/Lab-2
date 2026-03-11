public class MarsWeightTask {

    // variables
    static float earthWeightSmith = 70.0f;
    static float marsGravitySmith = 0.38f;
    static float marsWeightSmith;

    static double marsWeightDoubleSmith;
    static int marsWeightIntSmith;
    static char marsWeightCharSmith;
    static int charMathResultSmith;

    public static void main(String[] args) {

        marsWeightSmith = earthWeightSmith * marsGravitySmith;
        System.out.println("Mars weight from Earth weight.");

        marsWeightDoubleSmith = marsWeightSmith;
        System.out.printf("Double value: %.4f\n", marsWeightDoubleSmith);

        marsWeightIntSmith = (int) marsWeightDoubleSmith;
        System.out.println("Int value: " + marsWeightIntSmith);

        marsWeightCharSmith = (char) marsWeightIntSmith;
        System.out.println("Char value: " + marsWeightCharSmith);

        charMathResultSmith = marsWeightCharSmith + 5;
        System.out.println("Result after math: " + charMathResultSmith);
    }
}

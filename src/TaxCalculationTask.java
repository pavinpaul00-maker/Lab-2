import java.math.BigDecimal;

public class TaxCalculationTask {

    static double netPriceSmith = 9.99;
    static double vatRateSmith = 0.23;
    static double grossPriceSmith;
    static double soldValueSmith;
    static double backToNetSmith;

    static BigDecimal netPriceBDSmith = new BigDecimal("9.99");
    static BigDecimal vatRateBDSmith = new BigDecimal("0.23");
    static BigDecimal grossPriceBDSmith;
    static BigDecimal soldValueBDSmith;
    static BigDecimal backToNetBDSmith;

    public static void main(String[] args) {

        // calculation with double
        System.out.println("Calculation with double type.");

        grossPriceSmith = netPriceSmith * (1 + vatRateSmith);
        System.out.println("Gross price: " + grossPriceSmith);

        soldValueSmith = grossPriceSmith * 10000;
        System.out.println("Value for 10000 products: " + soldValueSmith);

        backToNetSmith = soldValueSmith / (1 + vatRateSmith);
        System.out.println("Value without VAT: " + backToNetSmith);

        System.out.println("--");

        // calculation with BigDecimal
        System.out.println("Calculation with BigDecimal type.");

        grossPriceBDSmith = netPriceBDSmith.multiply(BigDecimal.ONE.add(vatRateBDSmith));
        System.out.println("Gross price: " + grossPriceBDSmith);

        soldValueBDSmith = grossPriceBDSmith.multiply(new BigDecimal("10000"));
        System.out.println("Value for 10000 products: " + soldValueBDSmith);

        backToNetBDSmith = soldValueBDSmith.divide(BigDecimal.ONE.add(vatRateBDSmith));
        System.out.println("Value without VAT: " + backToNetBDSmith);

        System.out.println("--");

        System.out.println("Conclusion: double can make small rounding error.");
        System.out.println("BigDecimal give more exact money calculation.");
    }
}

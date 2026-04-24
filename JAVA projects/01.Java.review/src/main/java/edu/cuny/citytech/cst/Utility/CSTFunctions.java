package edu.cuny.citytech.cst.Utility;

import java.text.DecimalFormat;
import java.util.function.Function;

public class CSTFunctions {

    // Decimal formatter for currency formatting
    private static final DecimalFormat formatter = new DecimalFormat("#,###.00");

    // Function to format money
    public static Function<Double, String> formatMoney = amount -> "$" + formatter.format(amount);

    public static void main(String[] args) {
        // Test the function
        System.out.println(formatMoney.apply(1234567.89)); // Output: $1,234,567.89
    }
}

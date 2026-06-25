import java.text.NumberFormat;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        double presentValue = 10000.00;
        double[] growthRates = {0.08, 0.06, 0.05, 0.07};

        double recursiveForecast = FinancialForecast.calculateFutureValueRecursive(presentValue, growthRates, 0);
        double memoizedForecast = FinancialForecast.calculateFutureValueMemoized(presentValue, growthRates);

        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);

        System.out.println("Present Value: " + currencyFormatter.format(presentValue));
        System.out.println("Growth Rates: 8%, 6%, 5%, 7%");
        System.out.println("Recursive Forecast: " + currencyFormatter.format(recursiveForecast));
        System.out.println("Memoized Recursive Forecast: " + currencyFormatter.format(memoizedForecast));
        System.out.println();
        System.out.println("Time Complexity:");
        System.out.println("Basic recursive approach -> O(n), where n is the number of growth periods.");
        System.out.println("Memoized recursive approach -> O(n) for this single chain, while helping avoid repeated work if overlapping subproblems appear.");
        System.out.println();
        System.out.println("Optimization Note:");
        System.out.println(
                "To avoid excessive computation in larger recursive problems, use memoization to store previously calculated "
                        + "results or switch to an iterative approach when recursion depth becomes large."
        );
    }
}

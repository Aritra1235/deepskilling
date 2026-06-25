import java.util.HashMap;
import java.util.Map;

public class FinancialForecast {
    private FinancialForecast() {
    }

    public static double calculateFutureValueRecursive(double currentValue, double[] growthRates, int yearIndex) {
        if (yearIndex == growthRates.length) {
            return currentValue;
        }

        double nextValue = currentValue * (1 + growthRates[yearIndex]);
        return calculateFutureValueRecursive(nextValue, growthRates, yearIndex + 1);
    }

    public static double calculateFutureValueMemoized(double currentValue, double[] growthRates) {
        return calculateFutureValueMemoized(currentValue, growthRates, 0, new HashMap<>());
    }

    // Cache intermediate forecasts when the same remaining horizon is requested again.
    private static double calculateFutureValueMemoized(
            double currentValue,
            double[] growthRates,
            int yearIndex,
            Map<Integer, Double> cache
    ) {
        if (yearIndex == growthRates.length) {
            return currentValue;
        }

        if (cache.containsKey(yearIndex)) {
            return cache.get(yearIndex);
        }

        double nextValue = currentValue * (1 + growthRates[yearIndex]);
        double result = calculateFutureValueMemoized(nextValue, growthRates, yearIndex + 1, cache);
        cache.put(yearIndex, result);
        return result;
    }
}

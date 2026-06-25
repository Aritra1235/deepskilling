import java.util.Arrays;
import java.util.Comparator;

public class SearchAlgorithms {
    private SearchAlgorithms() {
    }

    public static Product linearSearch(Product[] products, int targetProductId) {
        for (Product product : products) {
            if (product.getProductId() == targetProductId) {
                return product;
            }
        }
        return null;
    }

    public static Product binarySearch(Product[] sortedProducts, int targetProductId) {
        int left = 0;
        int right = sortedProducts.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midProductId = sortedProducts[mid].getProductId();

            if (midProductId == targetProductId) {
                return sortedProducts[mid];
            }

            if (midProductId < targetProductId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return null;
    }

    public static Product[] getSortedProducts(Product[] products) {
        Product[] sortedProducts = Arrays.copyOf(products, products.length);
        Arrays.sort(sortedProducts, Comparator.comparingInt(Product::getProductId));
        return sortedProducts;
    }
}

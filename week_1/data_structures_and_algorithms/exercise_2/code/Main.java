public class Main {
    public static void main(String[] args) {
        Product[] products = {
                new Product(105, "Wireless Mouse", "Electronics"),
                new Product(101, "Notebook", "Stationery"),
                new Product(109, "Coffee Mug", "Home"),
                new Product(103, "Keyboard", "Electronics"),
                new Product(107, "Desk Lamp", "Furniture")
        };

        int targetProductId = 103;

        Product linearSearchResult = SearchAlgorithms.linearSearch(products, targetProductId);
        Product[] sortedProducts = SearchAlgorithms.getSortedProducts(products);
        Product binarySearchResult = SearchAlgorithms.binarySearch(sortedProducts, targetProductId);

        System.out.println("Linear Search Result: " + linearSearchResult);
        System.out.println("Binary Search Result: " + binarySearchResult);
        System.out.println();
        System.out.println("Complexity Analysis:");
        System.out.println("Linear Search -> Best: O(1), Average: O(n), Worst: O(n)");
        System.out.println("Binary Search -> Best: O(1), Average: O(log n), Worst: O(log n)");
        System.out.println();
        System.out.println("Recommendation:");
        System.out.println(
                "Binary search is more suitable when products are stored in sorted order because it scales better "
                        + "for large product catalogs. Linear search is simpler, but it becomes slower as the number "
                        + "of products grows."
        );
    }
}

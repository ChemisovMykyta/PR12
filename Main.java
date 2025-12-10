import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Product {
    private int id;
    private String category;
    private String name;
    private double price;

    public Product(int id, String category, String name, double price) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.price = price;
    }

    public String getCategory() { return category; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f", category, name, price);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id;
    }
}

public class Main {
    public static void main(String[] args) {
        runDemo();
        System.out.println("-------------------------");
        runTests();
    }

    public static void runDemo() {
        List<Product> products = getSampleData();

        Comparator<Product> multiComp = Comparator.comparing(Product::getCategory)
                .thenComparing(Comparator.comparingDouble(Product::getPrice).reversed())
                .thenComparing(Product::getName);

        System.out.println("Sorted (Category ASC -> Price DESC -> Name ASC):");
        products.stream().sorted(multiComp).forEach(System.out::println);

        Predicate<Product> priceRange = p -> p.getPrice() >= 500 && p.getPrice() <= 1500;
        Predicate<Product> nameMatch = p -> p.getName().contains("Pro");
        Predicate<Product> complexFilter = priceRange.and(nameMatch);

        System.out.println("\nFiltered (Price 500-1500 AND Name contains 'Pro'):");
        products.stream().filter(complexFilter).forEach(System.out::println);
    }

    public static void runTests() {
        System.out.println("\nRunning Tests...");
        int passed = 0;

        List<Product> list = new ArrayList<>();
        list.add(new Product(1, "B", "Item1", 100));
        list.add(new Product(2, "A", "Item2", 200));
        list.add(new Product(3, "A", "Item3", 300));

        Comparator<Product> c1 = Comparator.comparing(Product::getCategory)
                .thenComparing(Product::getPrice);

        list.sort(c1);

        if (list.get(0).getCategory().equals("A") && list.get(0).getPrice() == 200) passed++;
        else System.out.println("Test 1 Failed: Primary sort");

        if (list.get(1).getPrice() == 300) passed++;
        else System.out.println("Test 2 Failed: Secondary sort");

        Predicate<Product> p1 = p -> p.getPrice() > 150;
        long count = list.stream().filter(p1).count();
        if (count == 2) passed++;
        else System.out.println("Test 3 Failed: Simple filter");

        Predicate<Product> p2 = p -> p.getCategory().equals("A");
        long countComplex = list.stream().filter(p1.and(p2)).count();
        if (countComplex == 2) passed++;
        else System.out.println("Test 4 Failed: Complex filter");

        List<Product> empty = new ArrayList<>();
        empty.sort(c1);
        if (empty.isEmpty()) passed++;
        else System.out.println("Test 5 Failed: Empty list edge case");

        System.out.println("Tests passed: " + passed + "/5");
    }

    private static List<Product> getSampleData() {
        return Arrays.asList(
                new Product(1, "Laptop", "Dell XPS", 1200),
                new Product(2, "Laptop", "MacBook Air", 999),
                new Product(3, "Laptop", "MacBook Pro", 2000),
                new Product(4, "Phone", "iPhone 13", 800),
                new Product(5, "Phone", "Samsung S21", 800),
                new Product(6, "Phone", "iPhone 13 Pro", 1100),
                new Product(7, "Tablet", "iPad", 400)
        );
    }
}

import ua.model.Category;
import ua.model.Customer;
import ua.model.Item;
import ua.repository.CustomerRepository;
import ua.repository.ItemRepository;
import ua.util.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Utils.logger.info("=== ЛАБОРАТОРНА 6: Stream API ===");

        demonstrateStreams();

        comparePerformance();
    }

    private static void demonstrateStreams() {
        System.out.println("\n--- 1. Демонстрація методів пошуку ---");

        ItemRepository itemRepo = new ItemRepository();
        itemRepo.add(Item.create("MacBook", 2500.0, 10, Category.ELECTRONICS));
        itemRepo.add(Item.create("iPhone", 1200.0, 20, Category.ELECTRONICS));
        itemRepo.add(Item.create("Sofa", 500.0, 5, Category.CLOTHING));
        itemRepo.add(Item.create("Bread", 2.0, 100, Category.FOOD));

        System.out.println("Товари дешевші за 600$:");
        itemRepo.findByPriceRange(0, 600).forEach(System.out::println);

        System.out.printf("Загальна вартість складу: %.2f $\n", itemRepo.calculateTotalStockValue());

        System.out.println("Активні категорії: " + itemRepo.getAllCategories());

        CustomerRepository custRepo = new CustomerRepository();
        custRepo.add(Customer.register("Ivan", "Petrov", "ivan@gmail.com"));
        custRepo.add(Customer.register("John", "Doe", "john@yahoo.com"));
        custRepo.add(Customer.register("Anna", "Smith", "anna@gmail.com"));

        System.out.println("Клієнти з Gmail:");
        custRepo.findByEmailDomain("@gmail.com").forEach(System.out::println);

        System.out.println("Всі імена клієнтів: " + custRepo.getAllFullNames());
    }

    private static void comparePerformance() {
        System.out.println("\n--- 2. Порівняння продуктивності (1 млн об'єктів) ---");

        List<Item> largeList = generateLargeDataset(1_000_000);
        System.out.println("Дані згенеровано. Починаємо тест...");

        long startSeq = System.currentTimeMillis();
        long countSeq = largeList.stream()
                .filter(i -> i.price() < 500)
                .filter(i -> i.category() == Category.FOOD)
                .count();
        long endSeq = System.currentTimeMillis();
        System.out.printf("Sequential Stream: %d ms (Знайдено: %d)%n", (endSeq - startSeq), countSeq);

        long startPar = System.currentTimeMillis();
        long countPar = largeList.parallelStream()
                .filter(i -> i.price() < 500)
                .filter(i -> i.category() == Category.FOOD)
                .count();
        long endPar = System.currentTimeMillis();
        System.out.printf("Parallel Stream:   %d ms (Знайдено: %d)%n", (endPar - startPar), countPar);

        System.out.println("Примітка: ParallelStream ефективний тільки на великих масивах даних.");
    }

    private static List<Item> generateLargeDataset(int size) {
        List<Item> list = new ArrayList<>(size);
        Random random = new Random();
        Category[] categories = Category.values();

        for (int i = 0; i < size; i++) {
            double price = random.nextDouble() * 1000;
            Category cat = categories[random.nextInt(categories.length)];
            try {
                list.add(Item.create("Item" + i, price, 10, cat));
            } catch (Exception e) {
            }
        }
        return list;
    }
}
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.model.Category;
import ua.model.Item;
import ua.repository.ItemRepository;

import java.util.List;

class RepositoryStreamTest {

    private ItemRepository repo;

    @BeforeEach
    void setUp() {
        repo = new ItemRepository();
        repo.add(Item.create("Laptop", 1000.0, 5, Category.ELECTRONICS));
        repo.add(Item.create("Mouse", 50.0, 20, Category.ELECTRONICS));
        repo.add(Item.create("Milk", 30.0, 10, Category.FOOD));
        repo.add(Item.create("Bread", 20.0, 50, Category.FOOD));
    }

    @Test
    void testFindByPriceRange() {
        List<Item> result = repo.findByPriceRange(25.0, 60.0);

        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.stream().anyMatch(i -> i.name().equals("Mouse")));
        Assertions.assertTrue(result.stream().anyMatch(i -> i.name().equals("Milk")));
    }

    @Test
    void testFindByNameContains() {
        List<Item> result = repo.findByNameContains("ea");
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("Bread", result.get(0).name());
    }

    @Test
    void testCalculateTotalStockValue() {
        double total = repo.calculateTotalStockValue();
        Assertions.assertEquals(7300.0, total);
    }

    @Test
    void testUniqueCategories() {
        List<Category> categories = repo.getAllCategories();
        Assertions.assertEquals(2, categories.size());
    }
}
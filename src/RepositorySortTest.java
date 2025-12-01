import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ua.model.Category;
import ua.model.Item;
import ua.repository.ItemRepository;

import java.util.List;

class RepositorySortTest {

    @Test
    void testSortByPrice() {
        ItemRepository repo = new ItemRepository();
        Item cheap = Item.create("Cheap", 10.0, 5, Category.FOOD);
        Item expensive = Item.create("Expensive", 1000.0, 5, Category.ELECTRONICS);
        Item mid = Item.create("Mid", 500.0, 5, Category.CLOTHING);

        repo.add(cheap);
        repo.add(expensive);
        repo.add(mid);

        List<Item> sortedAsc = repo.sortByPrice(true);
        Assertions.assertEquals(cheap, sortedAsc.get(0));
        Assertions.assertEquals(mid, sortedAsc.get(1));
        Assertions.assertEquals(expensive, sortedAsc.get(2));

        List<Item> sortedDesc = repo.sortByPrice(false);
        Assertions.assertEquals(expensive, sortedDesc.get(0));
    }

    @Test
    void testNaturalOrderSort() {
        ItemRepository repo = new ItemRepository();
        Item b = Item.create("Banana", 20.0, 1, Category.FOOD);
        Item a = Item.create("Apple", 20.0, 1, Category.FOOD);
        Item c = Item.create("Cherry", 20.0, 1, Category.FOOD);

        repo.add(b);
        repo.add(a);
        repo.add(c);

        List<Item> sorted = repo.sortByName();

        Assertions.assertEquals("Apple", sorted.get(0).name());
        Assertions.assertEquals("Banana", sorted.get(1).name());
        Assertions.assertEquals("Cherry", sorted.get(2).name());
    }
}
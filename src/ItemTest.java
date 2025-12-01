import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ua.exception.InvalidDataException;
import ua.model.Category;
import ua.model.Item;

class ItemTest {

    @Test
    void testValidItemCreation() {
        Item item = Item.create("Test Item", 100.0, 10, Category.FOOD);

        Assertions.assertNotNull(item.id());
        Assertions.assertEquals("Test Item", item.name());
        Assertions.assertEquals(100.0, item.price());
    }

    @Test
    void testInvalidPriceThrowsException() {
        Assertions.assertThrows(InvalidDataException.class, () -> {
            Item.create("Bad Price", -50.0, 10, Category.FOOD);
        });
    }

    @Test
    void testNullCategoryThrowsException() {
        Assertions.assertThrows(InvalidDataException.class, () -> {
            Item.create("No Category", 100.0, 10, null);
        });
    }

    @Test
    void testDiscountCalculationLogic() {
        Item electronics = Item.create("TV", 1000, 1, Category.ELECTRONICS);
    }
}
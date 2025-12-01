import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.exception.InvalidDataException;
import ua.model.Category;
import ua.model.Item;
import ua.repository.GenericRepository;

import java.util.Optional;

class RepositoryTest {

    private GenericRepository<Item> repository;
    private Item testItem;

    @BeforeEach
    void setUp() {
        repository = new GenericRepository<>(Item::id);
        testItem = Item.create("Test Item", 100.0, 10, Category.FOOD);
    }

    @Test
    void testAddItem() {
        repository.add(testItem);
        Assertions.assertEquals(1, repository.getAll().size());
    }

    @Test
    void testFindByIdentity() {
        repository.add(testItem);

        Optional<Item> found = repository.findByIdentity(testItem.id());

        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals(testItem.name(), found.get().name());
    }

    @Test
    void testAddDuplicateThrowsException() {
        repository.add(testItem);
        Assertions.assertThrows(InvalidDataException.class, () -> {
            repository.add(testItem);
        });
    }

    @Test
    void testRemoveItem() {
        repository.add(testItem);
        repository.remove(testItem.id());

        Assertions.assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void testRemoveNonExistentItemThrowsException() {
        Assertions.assertThrows(InvalidDataException.class, () -> {
            repository.remove("fake-id");
        });
    }
}
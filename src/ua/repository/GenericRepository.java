package ua.repository;

import ua.exception.InvalidDataException;
import ua.util.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class GenericRepository<T> {

    protected final List<T> items = new ArrayList<>();
    protected final IdentityExtractor<T> extractor;

    public GenericRepository(IdentityExtractor<T> extractor) {
        this.extractor = extractor;
    }

    public void add(T entity) {
        String id = extractor.extractId(entity);
        if (findByIdentity(id).isPresent()) {
            throw new InvalidDataException("Об'єкт з таким ID вже існує: " + id);
        }
        items.add(entity);
        Utils.logger.info("Додано об'єкт. ID: " + id);
    }

    public void remove(String id) {
        items.removeIf(item -> extractor.extractId(item).equals(id));
    }

    public Optional<T> findByIdentity(String id) {
        return items.stream()
                .filter(item -> extractor.extractId(item).equals(id))
                .findFirst();
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public List<T> sortByIdentity(String order) {
        List<T> sortedList = new ArrayList<>(items);

        Comparator<T> idComparator = Comparator.comparing(extractor::extractId);

        if ("desc".equalsIgnoreCase(order)) {
            idComparator = idComparator.reversed();
        }

        sortedList.sort(idComparator);
        Utils.logger.info("Виконано сортування за ID (" + order + ")");
        return sortedList;
    }
}
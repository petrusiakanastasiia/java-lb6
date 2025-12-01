package ua.repository;

import ua.model.Category;
import ua.model.Item;
import ua.util.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ItemRepository extends GenericRepository<Item> {

    public ItemRepository() {
        super(Item::id);
    }

    public List<Item> sortByPrice(boolean ascending) {
        List<Item> sorted = new ArrayList<>(items);
        if (ascending) {
            sorted.sort(Item.BY_PRICE_ASC);
        } else {
            sorted.sort(Item.BY_PRICE_ASC.reversed());
        }
        Utils.logger.info("Товари відсортовано за ціною (" + (ascending ? "min->max" : "max->min") + ")");
        return sorted;
    }

    public List<Item> sortByName() {
        List<Item> sorted = new ArrayList<>(items);
        Collections.sort(sorted);
        Utils.logger.info("Товари відсортовано за назвою (A-Z)");
        return sorted;
    }

    public List<Item> findByNameContains(String part) {
        Utils.logger.info("Пошук товарів, що містять: '" + part + "'");
        return items.stream()
                .filter(item -> item.name().toLowerCase().contains(part.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Item> findByPriceRange(double min, double max) {
        Utils.logger.info(String.format("Пошук товарів з ціною від %.2f до %.2f", min, max));
        return items.stream()
                .filter(item -> item.price() >= min && item.price() <= max)
                .collect(Collectors.toList());
    }


    public List<Category> getAllCategories() {
        Utils.logger.info("Отримання унікальних категорій");
        return items.stream()
                .map(Item::category)
                .distinct()
                .collect(Collectors.toList());
    }

    public double calculateTotalStockValue() {
        Utils.logger.info("Розрахунок загальної вартості складу");
        return items.stream()
                .map(item -> item.price() * item.stock())
                .reduce(0.0, Double::sum);
    }

    public Map<Category, List<Item>> groupByCategory() {
        Utils.logger.info("Групування товарів за категоріями");
        return items.stream()
                .collect(Collectors.groupingBy(Item::category));
    }
}
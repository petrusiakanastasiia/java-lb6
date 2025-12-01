package ua.model;

import ua.util.Utils;
import java.util.Comparator;

public record Item(String id, String name, double price, int stock, Category category)
        implements Comparable<Item> { // <-- 1. Реалізуємо інтерфейс

    public Item {
        Utils.validateString(id, "ID");
        Utils.validateString(name, "Назва товару");
        Utils.validatePrice(price);
        Utils.validateStock(stock);
        Utils.validateNotNull(category, "Категорія");
    }

    public static Item create(String name, double price, int stock, Category category) {
        return new Item(Utils.generateId(), name, price, stock, category);
    }

    @Override
    public int compareTo(Item other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    public static final Comparator<Item> BY_PRICE_ASC = (i1, i2) -> Double.compare(i1.price, i2.price);

    public static final Comparator<Item> BY_STOCK = Comparator.comparingInt(Item::stock);
}
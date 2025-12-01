package ua.util;

import ua.exception.InvalidDataException;
import java.util.UUID;
import java.util.logging.Logger;

public class Utils {

    public static final Logger logger = Logger.getLogger("RetailStoreApp");

    public static void validateString(String value, String fieldName) {
        if (!ValidationHelper.isStringValid(value)) {
            // Логуємо помилку перед викиданням
            logger.warning("Валідація не пройшла для поля: " + fieldName);
            throw new InvalidDataException("Поле '" + fieldName + "' не коректне.");
        }
    }

    public static void validatePrice(double price) {
        if (!ValidationHelper.isPriceValid(price)) {
            logger.warning("Спроба встановити некоректну ціну: " + price);
            throw new InvalidDataException("Ціна не може бути від'ємною.");
        }
    }

    public static void validateStock(int stock) {
        if (!ValidationHelper.isStockValid(stock)) {
            logger.warning("Спроба встановити некоректну кількість: " + stock);
            throw new InvalidDataException("Кількість не може бути від'ємною.");
        }
    }

    public static void validateNotNull(Object o, String fieldName) {
        if (o == null) {
            logger.severe("Критична помилка: " + fieldName + " is NULL");
            throw new InvalidDataException(fieldName + " не може бути null.");
        }
    }

    public static String generateId() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
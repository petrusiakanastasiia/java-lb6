package ua.util;

import ua.exception.InvalidDataException;
import ua.model.Category;
import ua.model.Item;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileLoader {

    public static List<Item> loadItemsFromFile(String filePath) {
        List<Item> items = new ArrayList<>();
        Utils.logger.info("Початок зчитування файлу: " + filePath);

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;

                try {
                    String[] parts = line.split(",");

                    if (parts.length != 4) {
                        throw new InvalidDataException("Невірна кількість даних. Очікується 4 поля.");
                    }

                    String name = parts[0].trim();
                    double price = Double.parseDouble(parts[1].trim());
                    int stock = Integer.parseInt(parts[2].trim());
                    Category category = Category.valueOf(parts[3].trim().toUpperCase());

                    Item item = Item.create(name, price, stock, category);
                    items.add(item);

                    Utils.logger.fine("Завантажено товар: " + name);

                } catch (NumberFormatException e) {
                    Utils.logger.warning("Рядок " + lineNumber + ": Помилка формату чисел (" + e.getMessage() + ")");
                } catch (IllegalArgumentException e) {
                    Utils.logger.warning("Рядок " + lineNumber + ": Невідома категорія або помилка даних (" + e.getMessage() + ")");
                } catch (InvalidDataException e) {
                    Utils.logger.warning("Рядок " + lineNumber + ": Валідація не пройшла (" + e.getMessage() + ")");
                }
            }
        } catch (FileNotFoundException e) {
            Utils.logger.severe("Файл не знайдено: " + filePath);
            System.err.println("Критична помилка: Файл даних відсутній.");
        } catch (IOException e) {
            Utils.logger.severe("Помилка вводу-виводу: " + e.getMessage());
        } finally {
            Utils.logger.info("Операцію зчитування файлу завершено.");
        }

        return items;
    }
}
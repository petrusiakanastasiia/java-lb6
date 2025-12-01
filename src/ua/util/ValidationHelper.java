package ua.util;

class ValidationHelper {

    static boolean isStringValid(String input) {
        return input != null && !input.trim().isEmpty();
    }

    static boolean isPriceValid(double price) {
        return price >= 0;
    }

    static boolean isStockValid(int stock) {
        return stock >= 0;
    }

    static boolean isEmailValid(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
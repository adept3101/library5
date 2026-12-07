package data;

import java.util.ArrayList;
import java.util.List;


public class BookValidator {
    public static final int MIN_YEAR = 1000;
    public static final int MAX_YEAR = 2026;

    public static List<String> validate (Book book) {
        List<String> errors = new ArrayList<>();
        if (book == null) {
            errors.add("Книга отсутствует (null - значение)");
            return errors; }
        if (isBlank(book.getTitle())) errors.add("Вы не написали название");
        if (isBlank(book.getAuthor())) errors.add("Вы не указали автора");
        if (!isInRange(book.getPublishYear(),MIN_YEAR,MAX_YEAR)) {
            errors.add("Год выпуска вне диапазона!");
        }
        return errors;
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static boolean isInRange(int n, int lowerBound, int upperBound) {
        return n >= lowerBound && n <= upperBound;
    }

    public static boolean isValidName(String s) {
        return s != null && !s.trim().isEmpty() && s.trim().length() <= 150;
    }
    public static boolean isValidInt(String s, int min, int max) {
        try {
            int v = Integer.parseInt(s.trim());
            return v >= min && v <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}

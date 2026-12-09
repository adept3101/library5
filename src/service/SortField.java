package service;

import model.Book;

import java.util.Comparator;

/**
 * Поля книги, по которым можно сортировать.
 */
public enum SortField {
    TITLE("Название", (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle())),
    YEAR("Год выпуска", (a, b) -> Integer.compare(a.getPublishYear(), b.getPublishYear())),
    AUTHOR("Автор", (a, b) -> a.getAuthor().compareToIgnoreCase(b.getAuthor()));

    private final String displayName;
    private final Comparator<Book> comparator;

    SortField(String displayName, Comparator<Book> comparator) {
        this.displayName = displayName;
        this.comparator = comparator;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Comparator<Book> getComparator() {
        return comparator;
    }
}

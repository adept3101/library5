package data.input;

import data.Book;
import data.BookValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomBookSource implements BookSource {
    private static final String[] TITLES = {
            "Мастер и Маргарита", "Преступление и наказание", "Война и мир",
            "Дюна", "Чистый код", "Отцы и дети"
    };
    private static final String[] AUTHORS = {
            "М. Булгаков", "Ф. Достоевский", "Л. Толстой",
            "Ф. Герберт", "Р. Мартин", "И. Тургенев"
    };

    private final Random random;

    /** С seed набор данных воспроизводим — удобно для отладки. */
    public RandomBookSource(long seed) {
        this.random = new Random(seed);
    }

    public RandomBookSource() {
        this(System.currentTimeMillis());
    }

    @Override
    public List<Book> read(int length) {
        List<Book> books = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            String title = TITLES[random.nextInt(TITLES.length)];
            String author = AUTHORS[random.nextInt(AUTHORS.length)];
            int year = BookValidator.MIN_YEAR
                    + random.nextInt(BookValidator.MAX_YEAR - BookValidator.MIN_YEAR + 1);
            books.add(new Book.Builder(title, year, author).build());
        }
        return books;
    }

}



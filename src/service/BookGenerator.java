package service;

import collection.CustomList;
import model.Book;

import java.time.Year;
import java.util.Random;
import java.util.stream.Stream;

public final class BookGenerator {
    private static final String[] TITLES = {
        "Война и мир", "Преступление и наказание", "Мастер и Маргарита", "Евгений Онегин",
        "Мёртвые души", "Отцы и дети", "Анна Каренина", "Герой нашего времени", "Идиот", "Обломов"
    };
    private static final String[] AUTHORS = {
        "Лев Толстой", "Фёдор Достоевский", "Михаил Булгаков", "Александр Пушкин",
        "Николай Гоголь", "Иван Тургенев", "Михаил Лермонтов", "Иван Гончаров"
    };
    private static final int MIN_YEAR = 1800;

    private final Random random;

    public BookGenerator(Random random) {
        this.random = random;
    }

    public CustomList<Book> generate(int count) {
        return Stream.generate(this::randomBook)
                .limit(count)
                .collect(CustomList.collector());
    }

    private Book randomBook() {
        int maxYear = Year.now().getValue();
        return Book.builder()
                .setTitle(TITLES[random.nextInt(TITLES.length)])
                .setPublishYear(MIN_YEAR + random.nextInt(maxYear - MIN_YEAR + 1))
                .setAuthor(AUTHORS[random.nextInt(AUTHORS.length)])
                .build();
    }
}

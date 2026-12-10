package test;

import model.Book;

final class BookTest {

    private BookTest() {
    }

    static void run() {
        Book book = TestData.book("  Идиот ", 1869, "Фёдор Достоевский");
        TestRunner.assertEquals("Book: название обрезается", "Идиот", book.getTitle());
        TestRunner.assertEquals("Book: год", 1869, book.getPublishYear());
        TestRunner.assertEquals("Book: автор", "Фёдор Достоевский", book.getAuthor());
        TestRunner.assertEquals("Book: equals", book, TestData.book("Идиот", 1869, "Фёдор Достоевский"));
        TestRunner.check("Book: hashCode",
                book.hashCode() == TestData.book("Идиот", 1869, "Фёдор Достоевский").hashCode());

        TestRunner.assertThrows("Book: пустое название", IllegalArgumentException.class,
                () -> TestData.book(" ", 2000, "Автор"));
        TestRunner.assertThrows("Book: название с ';'", IllegalArgumentException.class,
                () -> TestData.book("A;B", 2000, "Автор"));
        TestRunner.assertThrows("Book: год слишком ранний", IllegalArgumentException.class,
                () -> TestData.book("Книга", 1000, "Автор"));
        TestRunner.assertThrows("Book: год из будущего", IllegalArgumentException.class,
                () -> TestData.book("Книга", 9999, "Автор"));
        TestRunner.assertThrows("Book: пустой автор", IllegalArgumentException.class,
                () -> TestData.book("Книга", 2000, ""));
        TestRunner.assertThrows("Book: автор с цифрами", IllegalArgumentException.class,
                () -> TestData.book("Книга", 2000, "Автор123"));
        TestRunner.assertThrows("Book: не заданы поля", IllegalArgumentException.class,
                () -> Book.builder().build());
    }
}

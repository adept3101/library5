package test;

import model.Book;
import validation.BookParser;

final class BookParserTest {

    private BookParserTest() {
    }

    static void run() {
        Book book = BookParser.parse("Мёртвые души;1842;Николай Гоголь");
        TestRunner.assertEquals("Parser: корректная строка",
                TestData.book("Мёртвые души", 1842, "Николай Гоголь"), book);
        TestRunner.assertThrows("Parser: мало полей", IllegalArgumentException.class,
                () -> BookParser.parse("Название;2000"));
        TestRunner.assertThrows("Parser: год не число", IllegalArgumentException.class,
                () -> BookParser.parse("Название;abc;Автор"));
        TestRunner.assertThrows("Parser: null", IllegalArgumentException.class,
                () -> BookParser.parse(null));
    }
}

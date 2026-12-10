package test;

import collection.CustomList;
import model.Book;
import service.OccurrenceCounter;

final class OccurrenceCounterTest {

    private OccurrenceCounterTest() {
    }

    static void run() {
        Book target = TestData.book("Идиот", 1869, "Фёдор Достоевский");
        Book other = TestData.book("Обломов", 1859, "Иван Гончаров");
        CustomList<Book> books = new CustomList<>();
        for (int i = 0; i < 37; i++) {
            books.add(i % 5 == 0 ? target : other);
        }
        int expected = 8;
        try {
            for (int threads : new int[] {1, 3, 8, 100}) {
                TestRunner.assertEquals("Counter: потоков " + threads, expected,
                        OccurrenceCounter.count(books, target, threads));
            }
            TestRunner.assertEquals("Counter: пустой список", 0,
                    OccurrenceCounter.count(new CustomList<Book>(), target, 4));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            TestRunner.check("Counter: прерывание", false);
        }
        TestRunner.assertThrows("Counter: 0 потоков", IllegalArgumentException.class, () -> {
            try {
                OccurrenceCounter.count(books, target, 0);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
}

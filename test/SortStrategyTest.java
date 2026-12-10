package test;

import collection.CustomList;
import model.Book;
import service.BookGenerator;
import service.SortField;
import strategy.BubbleSortStrategy;
import strategy.InsertionSortStrategy;
import strategy.QuickSortStrategy;
import strategy.SortContext;
import strategy.SortStrategy;

import java.util.Random;

final class SortStrategyTest {

    private SortStrategyTest() {
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static void run() {
        SortStrategy<Book>[] strategies = new SortStrategy[] {
            new BubbleSortStrategy<Book>(), new InsertionSortStrategy<Book>(), new QuickSortStrategy<Book>()
        };
        for (SortStrategy<Book> strategy : strategies) {
            SortContext<Book> context = new SortContext<>(strategy);
            for (SortField field : SortField.values()) {
                CustomList<Book> books = new BookGenerator(new Random(42)).generate(200);
                context.sort(books, field.getComparator());
                String name = "Sort: " + strategy.getName() + " / " + field.getDisplayName();
                TestRunner.check(name + " отсортировано", TestData.isSorted(books, field.getComparator()));
                TestRunner.assertEquals(name + " размер сохранён", 200, books.size());
            }
            CustomList<Book> empty = new CustomList<>();
            context.sort(empty, SortField.YEAR.getComparator());
            TestRunner.assertEquals("Sort: " + strategy.getName() + " пустой список", 0, empty.size());

            CustomList<Book> single = TestData.listOf(TestData.book("Идиот", 1869, "Фёдор Достоевский"));
            context.sort(single, SortField.TITLE.getComparator());
            TestRunner.assertEquals("Sort: " + strategy.getName() + " один элемент", 1, single.size());
        }
    }
}

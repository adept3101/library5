package test;

import collection.CustomList;
import model.Book;
import service.EvenValueSorter;
import service.SortField;
import strategy.BubbleSortStrategy;
import strategy.InsertionSortStrategy;
import strategy.QuickSortStrategy;
import strategy.SortStrategy;

final class EvenValueSorterTest {

    private EvenValueSorterTest() {
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static void run() {
        SortStrategy<Book>[] strategies = new SortStrategy[] {
            new BubbleSortStrategy<Book>(), new InsertionSortStrategy<Book>(), new QuickSortStrategy<Book>()
        };
        for (SortStrategy<Book> strategy : strategies) {
            CustomList<Book> books = TestData.listOf(
                    TestData.book("A", 2001, "Автор"),
                    TestData.book("B", 1998, "Автор"),
                    TestData.book("C", 1999, "Автор"),
                    TestData.book("D", 1990, "Автор"),
                    TestData.book("E", 2004, "Автор"));
            EvenValueSorter.sortEvenOnly(books, strategy, SortField.YEAR.getComparator(), Book::getPublishYear);

            int[] expected = {2001, 1990, 1999, 1998, 2004};
            boolean ok = true;
            for (int i = 0; i < expected.length; i++) {
                ok &= books.get(i).getPublishYear() == expected[i];
            }
            TestRunner.check("EvenSort: " + strategy.getName() + " нечётные на местах, чётные отсортированы", ok);
        }

        CustomList<Book> allOdd = TestData.listOf(
                TestData.book("A", 2001, "Автор"), TestData.book("B", 1999, "Автор"));
        EvenValueSorter.sortEvenOnly(allOdd, new QuickSortStrategy<>(), SortField.YEAR.getComparator(),
                Book::getPublishYear);
        TestRunner.assertEquals("EvenSort: все нечётные - без изменений", 2001, allOdd.get(0).getPublishYear());
    }
}

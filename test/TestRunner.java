package test;

/**
 * Минимальный самописный раннер тестов (без внешних библиотек).
 */
public final class TestRunner {
    private static int passed;
    private static int failed;

    private TestRunner() {
    }

    public static void main(String[] args) {
        BookTest.run();
        BookParserTest.run();
        CustomListTest.run();
        SortStrategyTest.run();
        EvenValueSorterTest.run();
        OccurrenceCounterTest.run();
        BookFileIoTest.run();

        System.out.println();
        System.out.println("Пройдено: " + passed + ", провалено: " + failed);
        System.exit(failed == 0 ? 0 : 1);
    }

    public static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[OK]   " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void assertEquals(String name, Object expected, Object actual) {
        boolean equal = expected == null ? actual == null : expected.equals(actual);
        check(name + (equal ? "" : " (ожидалось " + expected + ", получено " + actual + ")"), equal);
    }

    public static void assertThrows(String name, Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
            check(name + " (исключение не выброшено)", false);
        } catch (Throwable t) {
            check(name, type.isInstance(t));
        }
    }
}

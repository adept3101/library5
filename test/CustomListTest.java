package test;

import collection.CustomList;

import java.util.stream.IntStream;

final class CustomListTest {

    private CustomListTest() {
    }

    static void run() {
        CustomList<Integer> list = IntStream.range(0, 25).boxed().collect(CustomList.collector());
        TestRunner.assertEquals("CustomList: размер после расширения", 25, list.size());
        TestRunner.assertEquals("CustomList: get", 24, list.get(24));

        list.swap(0, 24);
        TestRunner.assertEquals("CustomList: swap", 24, list.get(0));

        list.set(1, 100);
        TestRunner.assertEquals("CustomList: set", 100, list.get(1));

        TestRunner.assertThrows("CustomList: выход за границы", IndexOutOfBoundsException.class,
                () -> list.get(25));
        TestRunner.check("CustomList: isEmpty", new CustomList<String>().isEmpty());
        TestRunner.assertEquals("CustomList: stream", 25L, list.stream().count());
    }
}

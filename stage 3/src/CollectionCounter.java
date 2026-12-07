import java.util.List;
import java.util.Objects;

public class CollectionCounter {

    public static <T> void printOccurrences(List<T> collection, T element)
            throws InterruptedException {

        int middle = collection.size() / 2;
        long[] counts = new long[2];

        Thread first = new Thread(() ->
                counts[0] = countRange(collection, element, 0, middle));

        Thread second = new Thread(() ->
                counts[1] = countRange(collection, element, middle, collection.size()));

        first.start();
        second.start();

        first.join();
        second.join();

        System.out.println("Количество вхождений элемента "
                + element + ": " + (counts[0] + counts[1]));
    }

    private static <T> long countRange(
            List<T> collection, T element, int from, int to) {

        long count = 0;

        for (int i = from; i < to; i++) {
            if (Objects.equals(collection.get(i), element)) {
                count++;
            }
        }

        return count;
    }
}
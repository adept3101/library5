import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.*;

public class BubbleSortEven<T> implements SortStrategy<T> {
    private final ToIntFunction<T> yearGetter;

    public BubbleSortEven(ToIntFunction<T> yearGetter) {
        this.yearGetter = yearGetter;
    }

    public void sort(List<T> items, Comparator<T> comparator) {
        List<Integer> evenIndexes = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            if (yearGetter.applyAsInt(items.get(i)) % 2 == 0) {
                evenIndexes.add(i);
            }
        }
        List<T> evenItems = new ArrayList<>(evenIndexes.size());
        for (int idx : evenIndexes) {
            evenItems.add(items.get(idx));
        }
        int n = evenItems.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (comparator.compare(evenItems.get(j), evenItems.get(j + 1)) > 0) {
                    T temp = evenItems.get(j);
                    evenItems.set(j, evenItems.get(j + 1));
                    evenItems.set(j + 1, temp);
                }
            }
        }

        for (int k = 0; k < evenIndexes.size(); k++) {
            items.set(evenIndexes.get(k), evenItems.get(k));
        }
    }
}

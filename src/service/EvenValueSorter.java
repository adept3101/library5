package service;

import collection.CustomList;
import strategy.SortStrategy;

import java.util.Comparator;
import java.util.function.ToIntFunction;

/**
 * Сортирует только элементы с чётным значением числового поля,
 * остальные остаются на исходных позициях.
 */
public final class EvenValueSorter {

    private EvenValueSorter() {
    }

    public static <T> void sortEvenOnly(CustomList<T> list,
                                        SortStrategy<T> strategy,
                                        Comparator<T> comparator,
                                        ToIntFunction<T> numericField) {
        CustomList<T> evens = new CustomList<>();
        CustomList<Integer> positions = new CustomList<>();
        for (int i = 0; i < list.size(); i++) {
            T element = list.get(i);
            if (numericField.applyAsInt(element) % 2 == 0) {
                evens.add(element);
                positions.add(i);
            }
        }
        strategy.sort(evens, comparator);
        for (int k = 0; k < evens.size(); k++) {
            list.set(positions.get(k), evens.get(k));
        }
    }
}

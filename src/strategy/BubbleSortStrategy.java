package strategy;

import collection.CustomList;

import java.util.Comparator;

public final class BubbleSortStrategy<T> implements SortStrategy<T> {

  @Override
  public void sort(CustomList<T> list, Comparator<T> comparator) {
    for (int i = 0; i < list.size() - 1; i++) {
      boolean swapped = false;
      for (int j = 0; j < list.size() - 1 - i; j++) {
        if (comparator.compare(list.get(j), list.get(j + 1)) > 0) {
          list.swap(j, j + 1);
          swapped = true;
        }
      }
      if (!swapped) {
        return;
      }
    }
  }

  @Override
  public String getName() {
    return "Пузырьковая";
  }
}

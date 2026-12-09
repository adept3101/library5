package strategy;

import collection.CustomList;

import java.util.Comparator;

public final class InsertionSortStrategy<T> implements SortStrategy<T> {

  @Override
  public void sort(CustomList<T> list, Comparator<T> comparator) {
    for (int i = 1; i < list.size(); i++) {
      T key = list.get(i);
      int j = i - 1;
      while (j >= 0 && comparator.compare(list.get(j), key) > 0) {
        list.set(j + 1, list.get(j));
        j--;
      }
      list.set(j + 1, key);
    }
  }

  @Override
  public String getName() {
    return "Вставками";
  }
}

package strategy;

import collection.CustomList;

import java.util.Comparator;

public final class QuickSortStrategy<T> implements SortStrategy<T> {

  @Override
  public void sort(CustomList<T> list, Comparator<T> comparator) {
    quickSort(list, comparator, 0, list.size() - 1);
  }

  private void quickSort(CustomList<T> list, Comparator<T> comparator, int low, int high) {
    if (low >= high) {
      return;
    }
    int pivotIndex = partition(list, comparator, low, high);
    quickSort(list, comparator, low, pivotIndex - 1);
    quickSort(list, comparator, pivotIndex + 1, high);
  }

  private int partition(CustomList<T> list, Comparator<T> comparator, int low, int high) {
    list.swap(low + (high - low) / 2, high);
    T pivot = list.get(high);
    int boundary = low;
    for (int i = low; i < high; i++) {
      if (comparator.compare(list.get(i), pivot) < 0) {
        list.swap(i, boundary);
        boundary++;
      }
    }
    list.swap(boundary, high);
    return boundary;
  }

  @Override
  public String getName() {
    return "Быстрая";
  }
}

package strategy;

import collection.CustomList;

import java.util.Comparator;
import java.util.Objects;

public final class SortContext<T> {
  private SortStrategy<T> strategy;

  public SortContext(SortStrategy<T> strategy) {
    setStrategy(strategy);
  }

  public void setStrategy(SortStrategy<T> strategy) {
    this.strategy = Objects.requireNonNull(strategy, "strategy");
  }

  public void sort(CustomList<T> list, Comparator<T> comparator) {
    strategy.sort(list, comparator);
  }
}

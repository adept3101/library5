package collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.stream.Collector;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public final class CustomList<T> implements Iterable<T> {
  private static final int DEFAULT_CAPACITY = 10;

  private Object[] elements = new Object[DEFAULT_CAPACITY];
  private int size;

  public void add(T element) {
    if (size == elements.length) {
      Object[] bigger = new Object[elements.length * 2];
      for (int i = 0; i < size; i++) {
        bigger[i] = elements[i];
      }
      elements = bigger;
    }
    elements[size++] = element;
  }

  public CustomList<T> addAll(CustomList<T> other) {
    for (T element : other) {
      add(element);
    }
    return this;
  }

  @SuppressWarnings({ "unchecked", "rawtypes" })
  public T get(int index) {
    checkIndex(index);
    return (T) elements[index];
  }

  public void set(int index, T element) {
    checkIndex(index);
    elements[index] = element;
  }

  public void swap(int i, int j) {
    T tmp = get(i);
    set(i, get(j));
    set(j, tmp);
  }

  public int size() {
    return size;
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public Stream<T> stream() {
    return IntStream.range(0, size).mapToObj(this::get);
  }

  public static <T> Collector<T, CustomList<T>, CustomList<T>> collector() {
    return Collector.of(CustomList::new, CustomList::add, CustomList::addAll);
  }

  @Override
  public Iterator<T> iterator() {
    return new Iterator<>() {
      private int cursor;

      @Override
      public boolean hasNext() {
        return cursor < size;
      }

      @Override
      public T next() {
        if (!hasNext()) {
          throw new NoSuchElementException();
        }
        return get(cursor++);
      }
    };
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder("[");
    for (int i = 0; i < size; i++) {
      if (i > 0) {
        sb.append(", ");
      }
      sb.append(elements[i]);
    }
    return sb.append(']').toString();
  }

  private void checkIndex(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Индекс " + index + ", размер " + size);
    }
  }
}

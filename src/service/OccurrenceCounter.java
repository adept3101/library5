package service;

import collection.CustomList;

/**
 * Многопоточный подсчёт количества вхождений элемента в коллекцию.
 */
public final class OccurrenceCounter {

  private OccurrenceCounter() {
  }

  public static <T> int count(CustomList<T> list, T target, int threadsCount) throws InterruptedException {
    if (threadsCount < 1) {
      throw new IllegalArgumentException("Число потоков должно быть >= 1");
    }
    int size = list.size();
    if (size == 0) {
      return 0;
    }
    int workers = Math.min(threadsCount, size);
    int chunk = (size + workers - 1) / workers;
    int[] partial = new int[workers];
    Thread[] threads = new Thread[workers];

    for (int w = 0; w < workers; w++) {
      final int index = w;
      final int from = w * chunk;
      final int to = Math.min(size, from + chunk);
      threads[w] = new Thread(() -> {
        int local = 0;
        for (int i = from; i < to; i++) {
          if (list.get(i).equals(target)) {
            local++;
          }
        }
        partial[index] = local;
      }, "counter-" + w);
      threads[w].start();
    }
    int total = 0;
    for (int w = 0; w < workers; w++) {
      threads[w].join();
      total += partial[w];
    }
    return total;
  }

  public static <T> void countAndPrint(CustomList<T> list, T target, int threadsCount)
      throws InterruptedException {
    int result = count(list, target, threadsCount);
    System.out.println("Количество вхождений (" + target + "): " + result);
  }
}

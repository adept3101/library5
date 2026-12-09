# Book Sorter

Консольное приложение на Java 17+ для сортировки книг (`Book`: название, год выпуска, автор).

## Возможности
- Цикл меню; выход только выбором пункта `0`.
- Заполнение массива: из файла, случайно, вручную (длина задаётся пользователем), везде через стримы и кастомный `CustomList` + `CustomList.collector()`.
- Валидация (`BookValidator`, `BookParser`): при вводе, при чтении файла и в `Book.Builder.build()`.
- Паттерн «Стратегия»: `SortStrategy` → `BubbleSortStrategy`, `InsertionSortStrategy`, `QuickSortStrategy`, контекст `SortContext`.
- Сортировка по любому из трёх полей (`SortField`).
- Доп. 1: `EvenValueSorter` — сортируются только книги с чётным годом, остальные остаются на местах.
- Доп. 2: `BookFileWriter` — запись в файл в режиме дозаписи.
- Доп. 3: заполнение через стримы в кастомную коллекцию.
- Доп. 4: `OccurrenceCounter` — многопоточный подсчёт вхождений книги.
- Тесты: самописный `TestRunner` (без библиотек).

## Формат файла
`Название;Год;Автор`, строки с `#` и пустые пропускаются (пример: `books.txt`).

## Сборка и запуск
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -Dfile.encoding=UTF-8 -cp build Main      # приложение
java -cp build TestRunner                      # тесты
```

package io;

import model.Book;
import validation.BookParser;

import java.util.Scanner;

/**
 * Ввод данных с консоли с повтором при ошибках.
 */
public final class ConsoleInput {
  private final Scanner scanner;

  public ConsoleInput(Scanner scanner) {
    this.scanner = scanner;
  }

  public String readLine(String prompt) {
    System.out.print(prompt);
    return scanner.nextLine().trim();
  }

  public int readInt(String prompt, int min, int max) {
    while (true) {
      String line = readLine(prompt);
      try {
        int value = Integer.parseInt(line);
        if (value >= min && value <= max) {
          return value;
        }
      } catch (NumberFormatException ignored) {
        // повторим запрос ниже
      }
      System.out.println("Введите целое число от " + min + " до " + max);
    }
  }

  public Book readBook(String prompt) {
    while (true) {
      String line = readLine(prompt);
      try {
        return BookParser.parse(line);
      } catch (IllegalArgumentException e) {
        System.out.println("Ошибка: " + e.getMessage());
      }
    }
  }
}

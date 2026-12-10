package model;

public final class Book {
  private final String title;
  private final int publishYear;
  private final String author;

  private Book(Builder builder) {
    this.title = builder.title.trim(); // trim() для удаления пробелов
    this.publishYear = builder.publishYear;
    this.author = builder.author.trim();
  }

  public static Builder builder() {
    return new Builder();
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public int getPublishYear() {
    return publishYear;
  }

  @Override
  public String toString() {
    return "Название " + title + ", год выпуска " + publishYear + ", автор " + author;
  }

  public static class Builder {
    private String title;
    private int publishYear;
    private String author;

    public Builder setTitle(String title) {
      this.title = title;
      return this;
    }

    public Builder setPublishYear(int year) {
      this.publishYear = year;
      return this;
    }

    public Builder setAuthor(String author) {
      this.author = author;
      return this;
    }

    public Book build() {
      return new Book(this);
    }

    @Override
    public boolean equals(Object o) {
      if (this == o)
        return true;
      if (!(o instanceof Book book))
        return false;
      return publishYear == book.publishYear
          && title.equals(book.title)
          && author.equals(book.author);
    }

    @Override
    public int hashCode() {
      return java.util.Objects.hash(title, publishYear, author);
    }
  }
}

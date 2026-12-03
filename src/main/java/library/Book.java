package library;

public class Book {

    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private boolean available;

    public Book(String isbn, String title, String author, int year) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN не может быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Автор не может быть пустым");
        }
        if (year < 1500 || year > 2100) {
            throw new IllegalArgumentException("Некорректный год издания");
        }

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        String status = available ? "доступна" : "выдана";
        return isbn + " | " + title + " | " + author + " | " + year + " | " + status;
    }
}

package library;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Library {

    private final Map<String, Book> books = new LinkedHashMap<>();

    public void add(Book book) {
        if (books.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Книга с таким ISBN уже есть");
        }

        books.put(book.getIsbn(), book);
    }

    public void remove(String isbn) {
        if (books.remove(isbn) == null) {
            throw new IllegalArgumentException("Книга не найдена");
        }
    }

    public Book findByIsbn(String isbn) {
        Book book = books.get(isbn);

        if (book == null) {
            throw new IllegalArgumentException("Книга не найдена");
        }

        return book;
    }

    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> all() {
        return new ArrayList<>(books.values());
    }

    public void borrow(String isbn) {
        Book book = findByIsbn(isbn);

        if (!book.isAvailable()) {
            throw new IllegalStateException("Книга уже выдана");
        }

        book.setAvailable(false);
    }

    public void returnBook(String isbn) {
        Book book = findByIsbn(isbn);

        if (book.isAvailable()) {
            throw new IllegalStateException("Книга уже в библиотеке");
        }

        book.setAvailable(true);
    }

    public int availableCount() {
        int count = 0;

        for (Book book : books.values()) {
            if (book.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public void save(Path path) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("isbn;title;author;year;available");

        for (Book book : books.values()) {
            lines.add(String.join(
                    ";",
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    String.valueOf(book.getYear()),
                    String.valueOf(book.isAvailable())
            ));
        }

        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public void load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        books.clear();

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);

            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split(";", -1);

            if (parts.length != 5) {
                throw new IllegalArgumentException("Некорректная строка: " + line);
            }

            Book book = new Book(
                    parts[0],
                    parts[1],
                    parts[2],
                    Integer.parseInt(parts[3])
            );
            book.setAvailable(Boolean.parseBoolean(parts[4]));
            books.put(book.getIsbn(), book);
        }
    }
}

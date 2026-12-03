package library;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryTest {

    private Book book(String isbn, String title, String author, int year) {
        return new Book(isbn, title, author, year);
    }

    @Test
    void addsBook() {
        Library library = new Library();
        library.add(book("1234567890", "Чистый код", "Роберт Мартин", 2008));

        assertEquals(1, library.all().size());
        assertTrue(library.findByIsbn("1234567890").isAvailable());
    }

    @Test
    void duplicateIsbnIsRejected() {
        Library library = new Library();
        library.add(book("1234567890", "Чистый код", "Роберт Мартин", 2008));

        assertThrows(
                IllegalArgumentException.class,
                () -> library.add(book("1234567890", "Другая книга", "Автор", 2010))
        );
    }

    @Test
    void invalidYearIsRejected() {
        assertThrows(
                IllegalArgumentException.class,
                () -> book("1234567890", "Книга", "Автор", 1200)
        );
    }

    @Test
    void borrowAndReturnBook() {
        Library library = new Library();
        library.add(book("1234567890", "Чистый код", "Роберт Мартин", 2008));

        library.borrow("1234567890");
        assertFalse(library.findByIsbn("1234567890").isAvailable());

        library.returnBook("1234567890");
        assertTrue(library.findByIsbn("1234567890").isAvailable());
    }

    @Test
    void cannotBorrowTwice() {
        Library library = new Library();
        library.add(book("1234567890", "Чистый код", "Роберт Мартин", 2008));
        library.borrow("1234567890");

        assertThrows(IllegalStateException.class, () -> library.borrow("1234567890"));
    }

    @Test
    void findsBooksByAuthor() {
        Library library = new Library();
        library.add(book("1", "Чистый код", "Роберт Мартин", 2008));
        library.add(book("2", "Гибкий код", "Роберт Мартин", 2011));
        library.add(book("3", "Java", "Брюс Эккель", 2019));

        List<Book> result = library.findByAuthor("мартин");

        assertEquals(2, result.size());
    }

    @Test
    void unknownIsbnIsRejected() {
        Library library = new Library();

        assertThrows(IllegalArgumentException.class, () -> library.findByIsbn("unknown"));
    }

    @Test
    void savesAndLoadsLibrary(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("books.csv");
        Library library = new Library();
        library.add(book("1234567890", "Чистый код", "Роберт Мартин", 2008));
        library.borrow("1234567890");

        library.save(file);

        Library loaded = new Library();
        loaded.load(file);

        assertEquals(1, loaded.all().size());
        assertFalse(loaded.findByIsbn("1234567890").isAvailable());
    }

    @Test
    void countsAvailableBooks() {
        Library library = new Library();
        library.add(book("1", "Книга 1", "Автор", 2000));
        library.add(book("2", "Книга 2", "Автор", 2001));
        library.borrow("1");

        assertEquals(1, library.availableCount());
    }
}

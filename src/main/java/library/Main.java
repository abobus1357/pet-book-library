package library;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("1 - добавить книгу");
            System.out.println("2 - показать все");
            System.out.println("3 - найти по автору");
            System.out.println("4 - выдать книгу");
            System.out.println("5 - вернуть книгу");
            System.out.println("6 - сохранить в файл");
            System.out.println("7 - загрузить из файла");
            System.out.println("0 - выход");
            System.out.print("Выбор: ");

            String command = scanner.nextLine().trim();

            try {
                switch (command) {
                    case "1" -> addBook(scanner, library);
                    case "2" -> printBooks(library.all());
                    case "3" -> findByAuthor(scanner, library);
                    case "4" -> borrow(scanner, library);
                    case "5" -> returnBook(scanner, library);
                    case "6" -> library.save(Path.of("books.csv"));
                    case "7" -> library.load(Path.of("books.csv"));
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (Exception error) {
                System.out.println("Ошибка: " + error.getMessage());
            }
        }
    }

    private static void addBook(Scanner scanner, Library library) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Название: ");
        String title = scanner.nextLine();
        System.out.print("Автор: ");
        String author = scanner.nextLine();
        System.out.print("Год: ");
        int year = Integer.parseInt(scanner.nextLine());

        library.add(new Book(isbn, title, author, year));
        System.out.println("Книга добавлена");
    }

    private static void findByAuthor(Scanner scanner, Library library) {
        System.out.print("Автор: ");
        String author = scanner.nextLine();
        printBooks(library.findByAuthor(author));
    }

    private static void borrow(Scanner scanner, Library library) {
        System.out.print("ISBN: ");
        library.borrow(scanner.nextLine());
        System.out.println("Книга выдана");
    }

    private static void returnBook(Scanner scanner, Library library) {
        System.out.print("ISBN: ");
        library.returnBook(scanner.nextLine());
        System.out.println("Книга возвращена");
    }

    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Книг нет");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }
}

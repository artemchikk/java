import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

public class StudentBookTask {
    public static void main(String[] args) {
        String filename = "students.txt";
        List<Student> students = new ArrayList<>();

        try (Stream<String> streamLines = Files.lines(Paths.get(filename))) {
            Iterator<String> iterator = streamLines.iterator();
            Student currentStudent = null;
            while (iterator.hasNext()) {
                String line = iterator.next().trim();
                if (line.isEmpty()) continue;
                
                if (line.contains(",")) {
                    if (currentStudent != null) {
                        String[] parts = line.split(",");
                        String title = parts[0].trim();
                        int pages = Integer.parseInt(parts[1].trim());
                        int year = Integer.parseInt(parts[2].trim());
                        currentStudent.getBooks().add(new Book(title, pages, year));
                    }
                } else {
                    currentStudent = new Student(line);
                    students.add(currentStudent);
                }
            }
        } catch (IOException e) {
            System.out.println("Проверьте, что файл " + filename + " существует.");
            return;
        }

        students.stream()
            .peek(System.out::println)
            .map(Student::getBooks)
            .flatMap(Collection::stream)
            .sorted(Comparator.comparingInt(Book::getPages))
            .distinct()
            .filter(book -> book.getYear() > 2000)
            .limit(3)
            .map(Book::getYear)
            .findFirst()
            .ifPresentOrElse(
                year -> System.out.println(year),
                () -> System.out.println("Книга отсутствует")
            );
    }
}

class Book {
    private String title;
    private int pages;
    private int year;

    public Book(String title, int pages, int year) {
        this.title = title;
        this.pages = pages;
        this.year = year;
    }

    public int getPages() { return pages; }
    public int getYear() { return year; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return pages == book.pages && year == book.year && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, pages, year);
    }
}

class Student {
    private String name;
    private List<Book> books = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public List<Book> getBooks() { return books; }

    @Override
    public String toString() {
        return "Студент: " + name;
    }
}
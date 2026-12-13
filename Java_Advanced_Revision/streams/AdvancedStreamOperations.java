package streams;
import java.util.*;
import java.util.stream.*;
public class AdvancedStreamOperations {
    record Book(String title,String genre,int pages) {}
    public static void main(String[] args) {
        List<Book> books=List.of(new Book("Algorithms","Tech",400),new Book("Java","Tech",300),new Book("Stories","Fiction",180));
        System.out.println(books.stream().collect(Collectors.groupingBy(Book::genre,Collectors.summingInt(Book::pages))));
        System.out.println(books.stream().collect(Collectors.partitioningBy(b->b.pages()>200)));
        books.stream().max(Comparator.comparingInt(Book::pages)).ifPresent(System.out::println);
        System.out.println(books.stream().map(Book::title).sorted().collect(Collectors.joining(", ")));
    }
}

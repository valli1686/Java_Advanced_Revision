package filehandling;
import java.nio.file.*;
import java.io.*;
import java.util.*;
import java.util.stream.*;
public class FileAnalyzer {
    public static void main(String[] args) {
        Path path=Path.of(args.length==0?"README.md":args[0]);
        try(Stream<String> lines=Files.lines(path)) {
            Map<String,Long> counts=lines.flatMap(s->Arrays.stream(s.toLowerCase(Locale.ROOT).split("[^a-z0-9]+"))).filter(s->!s.isEmpty()).collect(Collectors.groupingBy(s->s,Collectors.counting()));
            counts.entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey())).limit(5).forEach(System.out::println);
        } catch(IOException e) { System.err.println("Cannot read file: "+e.getMessage()); }
    }
}

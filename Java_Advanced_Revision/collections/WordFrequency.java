package collections;
import java.util.*;
public class WordFrequency {
    public static void main(String[] args) {
        String text="Java streams Java collections streams";
        Map<String,Integer> counts=new TreeMap<>();
        for(String word:text.toLowerCase(Locale.ROOT).split("\\s+")) counts.merge(word,1,Integer::sum);
        counts.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey())).forEach(System.out::println);
    }
}

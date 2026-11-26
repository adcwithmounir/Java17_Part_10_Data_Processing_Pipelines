import java.util.*;

public class TopPicks {
    public static void main(String[] args) {
        var titles = List.of("Dune", "Arcane", "Dark", "Ozark", "Dark", "Lupin", "Narcos");
        System.out.println(titles.stream().count());

        int letters = titles.stream().map(String::length).reduce(0, (a, b) -> a + b);
        System.out.println("Letters: " + letters);

        titles.stream()
            .distinct()
            .filter(t -> t.length() >= 5)
            .sorted()
            .limit(3)
            .forEach(System.out::println);
    }
}

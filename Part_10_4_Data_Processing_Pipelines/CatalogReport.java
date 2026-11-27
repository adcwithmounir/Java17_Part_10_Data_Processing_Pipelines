import java.util.*;
import static java.util.stream.Collectors.*;

public class CatalogReport {
    record Show(String title, String genre, int seasons) { }

    public static void main(String[] args) {
        var shows = new ArrayList<Show>();
        shows.add(new Show("Dark", "Sci-Fi", 3));
        shows.add(new Show("Lupin", "Crime", 3));
        shows.add(new Show("Ozark", "Crime", 4));
        shows.add(new Show("Arcane", "Animation", 2));
        shows.add(new Show("Narcos", "Crime", 3));
        System.out.println(shows.stream().map(Show::title).collect(joining(", ")));

        var perGenre = shows.stream().collect(groupingBy(Show::genre, TreeMap::new, counting()));
        System.out.println(perGenre);

        var titles = mapping(Show::title, toList());
        var longRun = shows.stream().collect(partitioningBy(s -> s.seasons() >= 3, titles));
        System.out.println(longRun);
    }
}

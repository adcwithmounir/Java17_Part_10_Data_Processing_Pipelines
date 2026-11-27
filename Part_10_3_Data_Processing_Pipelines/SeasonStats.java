import java.util.*;
import java.util.stream.*;

public class SeasonStats {
    public static void main(String[] args) {
        var minutes = List.of(48, 52, 45, 58, 50);
        int total = minutes.stream().mapToInt(m -> m).sum();
        System.out.println("Total: " + total + " min");

        var stats = minutes.stream().mapToInt(m -> m).summaryStatistics();
        System.out.println("Episodes: " + stats.getCount());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Shortest: " + stats.getMin() + ", longest: " + stats.getMax());

        IntStream.rangeClosed(1, 3)
            .mapToObj(n -> "Episode " + n + ": " + minutes.get(n - 1) + " min")
            .forEach(System.out::println);
    }
}

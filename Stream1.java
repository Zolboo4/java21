import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Stream;

public class Stream1 {

    public static void main(String[] args) {

        // Stream<String> stream = Stream.of("Hello", "World", "Java", "Stream");
        // stream.forEach(System.out::println);
        System.out.println("push git");
        Stream<String> st = Stream.of("w", "o", "r", "l", "d");
        int length = st.reduce(0, (i, s) -> i + s.length(), Integer::sum);
        System.out.println("Total length: " + length);

        // infinite stream
        Stream.generate(() -> "Elsa")
                .filter(n -> n.length() == 4)
                .sorted()
                .limit(2)
                .forEach(System.out::println);
    }

    public static OptionalDouble average(List<Integer> list) {
        if (list.isEmpty()) {
            return OptionalDouble.empty();
        }
        return list.stream().mapToInt(Integer::intValue).average();
    }

}

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Stream2 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        Optional<Integer> max = numbers.stream()
                .max(Integer::compareTo);
        Optional<Integer> min = numbers.stream()
                .min(Integer::compareTo);
        System.out.println(max);
        System.out.println(min);

        Optional<Integer> first = numbers.stream()
                .findFirst();
        System.out.println(first);

        int sum = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println(sum);


        List<Integer> result = numbers.stream()
                .filter(n -> n > 10)
                .collect(Collectors.toList());

        Set<Integer> result1 = numbers.stream()
                .collect(Collectors.toSet());
        System.out.println(result1);
    }
}

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Stream1 {
    public static void main(String[] args) {
        List<Integer> list1 = List.of(1, 2, 3, 4, 5);
        list1.stream().map(n -> n * 2).filter(n -> n < 5).forEach(System.out::println);

        List<List<Integer>> numbers = List.of(List.of(1, 2), List.of(3, 4), List.of(5, 6));

        numbers.stream().flatMap(list -> list.stream()).forEach(System.out::println);

        List<Integer> list2 = List.of(1, 2, 3, 1, 4, 5, 6, 4, 5);

        List<Integer> distinctEle = list2.stream().distinct().sorted(Comparator.reverseOrder()).toList(); //if want to sort in reverse order then use this comparator
        System.out.println(distinctEle);

        List<Integer> limitedList = list1.stream().skip(2).limit(3).toList();
        System.out.println(limitedList);

        List<Integer> list3 = list1.stream().map(n -> n * 2).peek(System.out::println).filter(n -> n < 6).toList();
        System.out.println(list3);

        list1.stream().takeWhile(n -> n < 4).forEach(System.out::println);

        list1.stream().dropWhile(n -> n < 4).forEach(System.out::println);


    }

}

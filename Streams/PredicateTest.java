import java.util.function.Predicate;

public class PredicateTest {
    public static void main(String[] args) {
        Predicate<Integer> isEven = x->x%2==0;
        Predicate<Integer> greater = x->x>10;
        System.out.println(isEven.test(1));
        System.out.println(isEven.and(greater).test(10));
        System.out.println(isEven.or(greater).test(10));
        System.out.println(isEven.negate().test(10));
    }
}

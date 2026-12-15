import java.util.function.Consumer;
import java.util.function.Supplier;

public class ConsumerSupplier {
    public static void main(String[] args) {
        Consumer<Integer> consumer = x->System.out.println(x);
        Consumer<Integer> printDouble = x->System.out.println(2*x);
        consumer.accept(1);
        consumer.accept(2);
        consumer.andThen(printDouble).accept(5);


        Supplier<Integer> getPrice = ()->10;
        System.out.println(getPrice.get());
    }
}

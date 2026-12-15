import java.util.function.Function;

public class FunctionTest {
    public static void main(String[] args) {
        Function<Integer,Integer> add = x->x+1;

        System.out.println(add.apply(2));
        add = add.andThen(x->x*2);
        System.out.println(add.apply(2));
        add = add.compose(x->x-1);//here parametrized function executed first and then first one
        System.out.println(add.apply(2));
    }
}

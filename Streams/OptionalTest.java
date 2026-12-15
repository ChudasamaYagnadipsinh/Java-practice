import java.util.Optional;

public class OptionalTest {
    public static void main(String[] args) {
        Optional<String> a = Optional.of("Java");

        Optional<String> b = Optional.ofNullable(null);

        Optional<String> c = Optional.empty();

        System.out.println(a.isPresent());
        System.out.println(b.isPresent());
        System.out.println(c.isPresent());

        System.out.println(a.get()); //do not call get without checking
//        System.out.println(b.get());  //gives NosuchElementException
//        System.out.println(c.get());

        String result = a.orElse("Unknown");
        System.out.println(result);


        Optional<String> name = Optional.empty();

        name.ifPresentOrElse(
                value -> System.out.println(value),
                () -> System.out.println("Name not found")
        );

        name.ifPresent(value ->
                System.out.println(value)
        );
    }
}

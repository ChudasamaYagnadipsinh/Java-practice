@java.lang.FunctionalInterface
interface calculator{
    double calculate(int a, int b);
}
public class FunctionalInterfaceTest {
    public static void main(String[] args) {
        calculator add = (a,b)->a+b;
        calculator sub = (a,b)->a-b;
        calculator mul = (a,b)->a*b;
        calculator div = (a,b)->a/b;

        System.out.println(add.calculate(3,4));
        System.out.println(sub.calculate(3,4));
        System.out.println(mul.calculate(3,4));
        System.out.println(div.calculate(3,4));
    }
}

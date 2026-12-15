import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ExcepT4 {
    public static void main(String[] args) {

        try (FileReader fr = new FileReader("D:\\YAGNADIPSINH\\GTP\\Pirimid\\Java\\Java-practice\\Exceptions\\file1.txt")) {
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}

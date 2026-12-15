import java.io.FileReader;
import java.io.FileNotFoundException;
import java.lang.ArithmeticException;

class ExcepT1 {
    public static void main(String[] args) {
        int a[] = {
                1, 2, 3, 4, 5
        };
        try {
            a[5] = 6;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
            e.printStackTrace();
        }

        int d = 5,f=0;
        try {
            FileReader fr = new FileReader("a.txt");
        }catch(FileNotFoundException e){
            System.out.println("File not found"+e.getMessage());
        }


        try{
            int res = d/f;
            FileReader fr = new FileReader("a.txt");
        }catch(ArithmeticException e)
        {
            System.out.println(e);
        }catch(FileNotFoundException e){
            System.out.println("File not found"+e.getMessage());
        }
    }
}
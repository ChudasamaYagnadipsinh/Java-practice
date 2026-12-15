class ExcepT2{
    public static void arithmeticException() throws ArithmeticException{
        System.out.println("Hello World");
        int a=5,b=0;
        int res = a/b;
    }
    public static void main(String[] args){
        try{
         arithmeticException();
        }catch(ArithmeticException e){
            System.out.println("Hello World");
        }
    }
}
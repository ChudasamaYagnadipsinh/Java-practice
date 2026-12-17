public class Thread3 {
    public static void main(String[] args) {
        Thread thread1 = new Thread(()->
        {
            for(int i=0;i<5;i++)
            {
               try {
                   System.out.println(i);

                   Thread.sleep(1000);
               }catch (InterruptedException e){
                   System.out.println("Thread interrupted");
               }
            }
        });

        thread1.start();
//        try {
//            thread1.join();
//        }catch (InterruptedException e){
//            e.printStackTrace();
//        }

//        thread1.sleep
        thread1.interrupt();



        System.out.println(Thread.currentThread().getName());

    }
}

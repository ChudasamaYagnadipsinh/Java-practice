class Counter {

    int count = 0;

    synchronized void increment() { //here it will take instance level lock.if the count is staic variable then it will take class level lock
        count++;
    }
}
public class CounterExample {
    public static void main(String[] args)
             {

        Counter counter = new Counter();

        Runnable task = () -> {

            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
       try {
           t1.join();
           t2.join();
       }catch (InterruptedException e){
           e.printStackTrace();
       }

        System.out.println(counter.count);
    }
}

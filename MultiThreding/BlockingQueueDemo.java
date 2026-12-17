import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueDemo {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue =
                new ArrayBlockingQueue<>(3);

        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 10; i++) {

                    queue.put(i);

                    System.out.println("Produced: " + i);
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        });

        Thread consumer = new Thread(() -> {

            try {
                while (true) {

                    int value = queue.take();

                    System.out.println("Consumed: " + value);
                    if(value==10)
                        break;
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        });

        producer.start();
        consumer.start();
    }
}
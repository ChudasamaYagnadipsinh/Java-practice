import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer {

    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity = 3;

    public synchronized void produce(int value)
            throws InterruptedException {

        while (queue.size() == capacity) {

            System.out.println("Buffer full. Producer waiting...");

            wait();
        }

        queue.add(value);

        System.out.println("Produced: " + value);

        notifyAll();
    }

    public synchronized int consume()
            throws InterruptedException {

        while (queue.isEmpty()) {

            System.out.println("Buffer empty. Consumer waiting...");

            wait();
        }

        int value = queue.remove();

        System.out.println("Consumed: " + value);

        notifyAll();

        return value;
    }
}

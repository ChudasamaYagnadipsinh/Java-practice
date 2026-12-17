public class ProducerConsumerDemo {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 10; i++) {

                    buffer.produce(i);

                    Thread.sleep(500);
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        }, "Producer");

        Thread consumer = new Thread(() -> {

            try {
                for (int i = 1; i <= 10; i++) {

                    buffer.consume();

                    Thread.sleep(1000);
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        }, "Consumer");

        producer.start();
        consumer.start();
    }
}
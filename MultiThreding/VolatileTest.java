public class VolatileTest {
    public static void main(String[] args)
            throws InterruptedException {

        SharedData data = new SharedData();

        Thread worker = new Thread(data::work);

        worker.start();

        Thread.sleep(1);

        data.running = false;

        System.out.println("Main stopped the worker");
    }
}

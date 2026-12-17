class ReportWorker implements Runnable {

    @Override
    public void run() {

        System.out.println("Report generation started");

        try {

            for (int i = 1; i <= 10; i++) {

                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Report cancelled");
                    return;
                }

                System.out.println("Processing batch: " + i);

                Thread.sleep(1000);
            }

            System.out.println("Report completed");

        } catch (InterruptedException e) {

            System.out.println("Report interrupted");

            Thread.currentThread().interrupt();
        }
    }
}

public class ReportExample {
    public static void main(String[] args)
            throws InterruptedException {

        Thread worker = new Thread(
                new ReportWorker(),
                "report-worker"
        );

        worker.start();

        Thread.sleep(3500);

        System.out.println("Requesting cancellation...");

        worker.interrupt();

        worker.join();

        System.out.println("Main completed");
    }
}

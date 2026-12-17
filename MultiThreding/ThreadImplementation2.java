class JobHandler implements Runnable {
    private String job;
    public JobHandler(String job) {
        this.job = job;
    }
    @Override
    public void run() {
        System.out.println("Job "+job+" Is handled By "+Thread.currentThread().getName());
    }
}
public class ThreadImplementation2 {
    public static void main(String[] args) {
        JobHandler jobHandler1 = new JobHandler("job1");
        JobHandler jobHandler2 = new JobHandler("job2");

        Thread thread1 = new Thread(jobHandler1);
        Thread thread2 = new Thread(jobHandler2);
        thread1.setName("job1-handler");
        System.out.println(thread1.getState());
        System.out.println(thread1.getName());
        thread1.start();
        System.out.println(thread1.getState());
        thread2.start();
    }
}

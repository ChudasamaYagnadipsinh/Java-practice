class CookingTask extends Thread
{
    private String task;
    public CookingTask(String task)
    {
        this.task = task;
    }
    public void run()
    {
        System.out.println("Task "+task+" is Done By "+Thread.currentThread().getName());
    }
}
public class Thread1 {
    public static void main(String[] args) {
        Thread thread1 = new CookingTask("pasta");
        Thread thread2 = new CookingTask("maggie");
        Thread thread3 = new CookingTask("Pizza");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}

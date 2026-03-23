package thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class threadpool {
    public static void main(String[] args) {
         // Create a thread pool with 2 threads
        ExecutorService pool = Executors.newFixedThreadPool(3);
        // Submit 5 tasks
        for (int i = 1; i <= 10; i++) {
            pool.submit(new MyTask("Task-" + i));
        }// Shutdown the pool 
        pool.shutdown();
    }}
class MyTask implements Runnable {
    private String name;
    MyTask(String name) { this.name = name; }
    public void run() {
        System.out.println(name + " is running in " + Thread.currentThread().getName());
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        System.out.println(name + " finished in " + Thread.currentThread().getName());
    }
}

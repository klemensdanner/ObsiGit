package swj3.threading.pc;

public class Consumer implements Runnable {
    private final TaskQueue taskQueue;

    public Consumer(TaskQueue taskQueue) {
        this.taskQueue = taskQueue;
    }

    @Override
    public void run() {
        // check between tasks
        Thread consumerThread = Thread.currentThread();
        String threadName = consumerThread.getName();
        try {
            while (!consumerThread.isInterrupted()) {
                Task task = taskQueue.take();
                System.out.printf("Consumer start (%s)%n --> %s%n", threadName, task);
                task.execute();
                System.out.printf("Consumer start (%s)%n --> %s%n", threadName, task);
            }

            System.out.printf("Consumer (%s)%n interrupted", threadName);
        } catch (InterruptedException ex) {
            System.out.printf("Consumer (%s)%n interrupted (exception)", threadName);
            Thread.currentThread().interrupt();
        }
    }
}

package swj3.threading.pc;

public class main {
    private static void produceFactorialTasks(TaskQueue taskQueue) {
        String threadName = Thread.currentThread().getName();

        try {
            for (int i = 0; i < 100; i++) {
                int number = (int)  (Math.random() * 100) + 1;
                Task task = new FactorialTask(number);
                System.out.printf("Producer (%s)%n ++> %s%n", threadName, task);
                taskQueue.put(task);
                Thread.sleep(1_500);
            }
            System.out.printf("Producer (%s)%n terminated%n", threadName);
        } catch (InterruptedException ex) {
            System.out.printf("Producer (%s)%n interrupted (exception) %n", threadName);

        }
    }

    private static void testTaskQueue() throws InterruptedException {
        final TaskQueue taskQueue = new TaskQueue(5); // must at least be effectivly final for lamda expression

        Runnable consumer1 = new Consumer(taskQueue);
        Thread consumerThread1 = Thread.ofPlatform()
                .name("consumerThread")
                .daemon()
                .start(() -> produceFactorialTasks(taskQueue));


        Runnable consumer2 = new Consumer(taskQueue);
        Thread consumerThread2 = Thread.ofPlatform()
                .name("consumerThread")
                .daemon()
                .start(() -> produceFactorialTasks(taskQueue));


        Runnable consumer3 = new Consumer(taskQueue);
        Thread consumerThread3 = Thread.ofPlatform()
                .name("consumerThread")
                .daemon()
                .start(() -> produceFactorialTasks(taskQueue));

        Thread producerThread1 = Thread.ofPlatform()
                .daemon()
                .name("producer-thread-1")
                .start(() -> produceFactorialTasks(taskQueue));
        Thread.sleep(30_000);
    }

    static void main() throws InterruptedException {
        testTaskQueue();
    }
}

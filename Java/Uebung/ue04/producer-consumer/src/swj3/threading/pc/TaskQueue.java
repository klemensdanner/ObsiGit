package swj3.threading.pc;

import java.util.LinkedList;
import java.util.Queue;

public class TaskQueue {
    private final Queue<Task> queue = new LinkedList<>();
    private final int capacity;

    public TaskQueue(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(Task task) throws InterruptedException { // markiert als threadsafe - so wie mit dem LOCK
        //synchronized (this) {
            // code
        //} synchronized keyword is syntactic sugar dafür

        while (queue.size() == capacity) {
            System.out.printf("TaskQueue (%d/%d)%n ==> %s: <full>%n", queue.size(), capacity, task);
            wait(); // wir lassen den thread warten bis er interrupted wird
        }

        queue.offer(task);
        System.out.printf("TaskQueue (%d/%d)%n ==> %s%n", queue.size(), capacity, task);
        notifyAll(); // wakes up all waiting threads, lang genug gewartet
                    //  Unterschied zu interrupt: bei interrupt wirft der thread eine interruptedException


    }

    public synchronized Task take() throws InterruptedException{
        while (queue.isEmpty()) {
            System.out.printf("Taskqueue (0/%d)%n <== <empty>%n", capacity);
            wait();
        }
        Task task = queue.poll();
        System.out.printf("TaskQueue (%d/%d)%n <== %s%n", queue.size(), capacity, task);
        notifyAll();
        return null;
    }
}

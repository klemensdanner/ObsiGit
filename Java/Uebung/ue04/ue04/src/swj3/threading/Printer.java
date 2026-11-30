package swj3.threading;

import java.util.Random;

public class Printer extends Thread {
    private char          ch;
    private int           rows;
    private int           cols;



    public static final Object LOCK = new Object();
    // alle Insanzen teilen diesen LOCK - wichtig! somit kann nur eine Instanz den code ausfphren


    public void print2() {
        Random r = new Random();


        // das ist eine critical region, es soll nicht gleichzeitig das ausgeführt werden

        for (int i = 0; i < rows; i++) {
            synchronized (LOCK) { // somit ist jede Zeile vollständig, Zeilen aber in unterschiedlicher reihenfolge
                for (int j = 0; j < cols; j++) {
                    System.out.print(ch);
                    sleep(r.nextInt(10));
                }
                System.out.printf(" carrier thread %s)%n", Thread.currentThread());
            }
            Thread.yield(); // aktueller thread ist mit seiner Arbeit fertig -- Hinweis ans Betriebssystem
        }


    }


    @Override
    public void run() {
        print2();
    }

    public Printer(char ch, int rows, int cols) {
        this.ch = ch;
        this.rows = rows;
        this.cols = cols;
    }

    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        }
        catch (InterruptedException e) {
        }
    }

    public void print1() {
        Random r = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(ch);
                sleep(r.nextInt(10));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.printf("start main (thread: %s)%n", Thread.currentThread()); // currentThread gibt aktuellen thread
        Printer p1 = new Printer('x', 10, 60);
        Printer p2 = new Printer('o', 10, 60);

        //p1.print1();
        //p2.print1();
      //Thread t1 = Thread.ofPlatform().daemon().name("P1").start(p1); // dem start wird ein runnable übergeben, Thread implementiert auch runnable
      //Thread t2 = Thread.ofPlatform().daemon().name("P2").start(p2);
        // das führt zu verzahnter Ausführung -- scheduler teilt zu
        // hier ist die Reihenfolge nicht garantiert!
        // eine einzige Printf ausgabe ist threadsafe, d.h. es wird nicht aufgesplittet

        // es gibt auch virtual threads: diese werden von der JVM in echte threads eingeteilt
        // sie sind implizit deamon threads, es wird also nicht darauf gewartet.
    //Thread t1 = Thread.ofVirtual().name("P1").start(p1); // dem start wird ein runnable übergeben, Thread implementiert auch runnable
    //Thread t2 = Thread.ofVirtual().name("P2").start(p2);

        Thread t1 = p1;
        Thread t2 = p2;
        t1.setName("P1");
        t2.setName("P2");
        t1.start();
        t2.start();




        try {
            t1.join(); // das wartet solange, bis der aktuelle thread (main) und t1 zusammengewartet haben
            t2.join(); // checked exception muss man fangen
        } catch (InterruptedException ex) {}


        System.out.printf("end main (thread: %s)%n", Thread.currentThread()); // currentThread gibt aktuellen thread
        // solange min. 1 userthread läuft beendet sich das Hauptprogramm nicht
        // manchmal will man das aber eher nicht, man kann festlegen dass sich userthreads beenden,
        // wenn die Hauptanwendung beendet ist --> deamon thread
        // -- Thread t2 = Thread.ofPlatform().daemon().name("P2").start(p2); das geht so
        // es gibt immer einen main thread, der heißt "main"
    }
}
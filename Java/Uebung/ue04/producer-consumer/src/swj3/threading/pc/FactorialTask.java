package swj3.threading.pc;

import java.math.BigInteger;

public record FactorialTask(int number) implements Task {
    @Override
    public void execute() {
        String threadName = Thread.currentThread().getName();
        try {
            BigInteger result = BigInteger.ONE;
            for (int i = 2; i < number; i++) {
                result = result.multiply(BigInteger.valueOf(i));
                Thread.sleep(20); // unterbrechbar von außen
            }
            System.out.printf("%s (%s)%n %d! = %s%n", this, threadName, number, result);
        } catch (InterruptedException ex) {
            System.out.printf("%s (%s)%n interrupted%n", this, threadName);
            Thread.currentThread().interrupt();
        }

        // prüfen ob ein thread interrupted ist:
   //     Thread.currentThread().isInterrupted(); // returns true if interrupted, does not modify the state
   //     Thread.interrupted(); // returns true if interrupted and clears the state

       // public void execute() {
         //   while (!Thread.currentThread().isInterrupted()) {
                //computation...
         //   }
      //  }


    }

    @Override
    public String toString() {
        return "FactorialTask(%d)".formatted(number);
    }
}

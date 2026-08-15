import java.util.*;
// Thread 3: Common Numbers
class CommonThread extends Thread {
    public void run() {
        System.out.println("Common numbers are:");

        for (int i = 0; i < PrimeThread.primes.size(); i++) {
            int num = PrimeThread.primes.get(i);

            if (FibonacciThread.fib.contains(num)) {
                System.out.print(num + " ");
            }
        }
    }
}

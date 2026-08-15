import java.util.*;

// Thread 1: Prime Numbers
class PrimeThread extends Thread {
    static ArrayList<Integer> primes = new ArrayList<>();

    public void run() {
        for (int i = 2; i <= 1000; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0)
                    count++;
            }
            if (count == 2) {
                primes.add(i);
            }
        }
        System.out.println("Prime numbers generated");
    }
}

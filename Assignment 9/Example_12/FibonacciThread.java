import java.util.*;
// Thread 2: Fibonacci Numbers
class FibonacciThread extends Thread {
    static ArrayList<Integer> fib = new ArrayList<>();

    public void run() {
        int a = 0, b = 1;

        while (a <= 1000) {
            fib.add(a);
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println("Fibonacci series generated");
    }
}
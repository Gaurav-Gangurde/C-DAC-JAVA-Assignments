import java.util.*;

public class MultiThreadNumbers {
    public static void main(String[] args) throws Exception {
        PrimeThread t1 = new PrimeThread();
        FibonacciThread t2 = new FibonacciThread();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        CommonThread t3 = new CommonThread();
        t3.start();
    }
}
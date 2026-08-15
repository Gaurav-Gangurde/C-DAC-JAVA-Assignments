public class MultiFileWordCount {
    public static void main(String[] args) {

        // Create threads for multiple files
        WordCountThread t1 = new WordCountThread("aaa.txt");
        WordCountThread t2 = new WordCountThread("message.txt");

        // Start threads
        t1.start();
        t2.start();
    }
}
import java.io.*;

// Thread class
class WordCountThread extends Thread {
    String fileName;

    WordCountThread(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            int wordCount = 0;
            String line;

            while ((line = br.readLine()) != null) {
                String words[] = line.split(" ");
                wordCount += words.length;
            }

            br.close();

            System.out.println("File: " + fileName + " -> Word Count: " + wordCount);

        } catch (Exception e) {
            System.out.println("Error reading file: " + fileName);
        }
    }
}

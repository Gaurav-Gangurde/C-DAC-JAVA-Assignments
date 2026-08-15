import java.io.*;
import java.util.*;

public class DuplicateWordsFile {
    public static void main(String[] args) throws Exception {

        FileReader fr = new FileReader("aaa.txt");
        BufferedReader br = new BufferedReader(fr);

        String line;
        String content = "";

        while ((line = br.readLine()) != null) {
            content += line + " ";
        }
        br.close();

        content = content.toLowerCase();
        String words[] = content.split(" ");

        System.out.println("Duplicate words are:");

        for (int i = 0; i < words.length; i++) {
            int count = 1;

            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j]) && !words[i].equals("0")) {
                    count++;
                    words[j] = "0"; // mark as visited
                }
            }

            if (count > 1 && !words[i].equals("0")) {
                System.out.println(words[i] + " : " + count);
            }
        }
    }
}
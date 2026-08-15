import java.io.*;

public class CaesarCipher {

    
    public static String encrypt(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                ch = (char) ((ch - base + 3) % 26 + base);
            }

            result += ch;
        }
        return result;
    }

    public static String decrypt(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                ch = (char) ((ch - base - 3 + 26) % 26 + base);
            }

            result += ch;
        }
        return result;
    }

    public static void main(String[] args) throws Exception {

        FileWriter fw = new FileWriter("C:/Users/gaura/Desktop/Sample Java/message.txt");

        String original = "Hello World";
        String encrypted = encrypt(original);

        fw.write(encrypted);
        fw.close();

        System.out.println("Encrypted text written to file: " + encrypted);

        FileReader fr = new FileReader("C:/Users/gaura/Desktop/Sample Java/message.txt");
        BufferedReader br = new BufferedReader(fr);

        String cipherText = br.readLine();
        br.close();

        String decrypted = decrypt(cipherText);

        FileWriter fw2 = new FileWriter("C:/Users/gaura/Desktop/Sample Java/aaa.txt");
        fw2.write(decrypted);
        fw2.close();

        System.out.println("Decrypted text written to file: " + decrypted);
    }
}
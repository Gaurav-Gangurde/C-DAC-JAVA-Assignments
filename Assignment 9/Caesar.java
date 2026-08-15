
public class Caesar {
    public static void main(String[] args) throws Exception {

        // Step 1: Write encrypted message to enc_message.txt
        FileWriter fw = new FileWriter("C:/Users/gaura/Desktop/Sample Java/message.txt");

        String original = "Hello World";
        String encrypted = encrypt(original);

        fw.write(encrypted);
        fw.close();

        System.out.println("Encrypted text written to file: " + encrypted);

        // Step 2: Read encrypted file
        // FileReader fr = new FileReader("C:/Users/gaura/Desktop/Sample Java/message.txt");
        BufferedReader br = new BufferedReader(new FileReader("C:/Users/gaura/Desktop/Sample Java/message.txt"));

        String cipherText = br.readLine();
        br.close();

        // Step 3: Decrypt and write to dec_message.txt
        String decrypted = decrypt(cipherText);

        FileWriter fw2 = new FileWriter("C:/Users/gaura/Desktop/Sample Java/aaa.txt");
        fw2.write(decrypted);
        fw2.close();

        System.out.println("Decrypted text written to file: " + decrypted);
    }
}

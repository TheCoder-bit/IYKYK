import java.util.*;

public class MultiplicativeCipher {

    static String encrypt(String text, int key) {
        StringBuilder res = new StringBuilder();
        for (char c : text.toLowerCase().toCharArray())
            res.append((char) ((c * key) % 256));
        return res.toString();
    }

    static String decrypt(String text, int key) {
        int inv = modInverse(key, 256);
        StringBuilder res = new StringBuilder();
        for (char c : text.toCharArray())
            res.append((char) ((c * inv) % 256));
        return res.toString();
    }


    static int modInverse(int a, int m) {
        for (int i = 1; i < m; i++)
            if ((a * i) % m == 1) return i;
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter key: ");
        int key = sc.nextInt();

        String enc = encrypt(text, key);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + decrypt(enc, key));
    }
}
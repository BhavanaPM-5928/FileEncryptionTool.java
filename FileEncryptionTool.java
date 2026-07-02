import java.util.Scanner;

public class FileEncryptionTool {

    public static String encrypt(String text, int key) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {

                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                ch = (char)((ch - base + key) % 26 + base);
            }

            result += ch;
        }

        return result;
    }

    public static String decrypt(String text, int key) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {

                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                ch = (char)((ch - base - key + 26) % 26 + base);
            }

            result += ch;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int key = 3;

        while (true) {

            System.out.println("\n===== FILE ENCRYPTION TOOL =====");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Text: ");
                    String text = sc.nextLine();

                    System.out.println("Encrypted Text:");
                    System.out.println(encrypt(text, key));

                    break;

                case 2:

                    System.out.print("Enter Encrypted Text: ");
                    String encrypted = sc.nextLine();

                    System.out.println("Original Text:");
                    System.out.println(decrypt(encrypted, key));

                    break;

                case 3:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
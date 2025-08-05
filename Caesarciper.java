public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26;

        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                result.append((char)(((ch - 'A' + shift + 26) % 26) + 'A'));
            } else if (Character.isLowerCase(ch)) {
                result.append((char)(((ch - 'a' + shift + 26) % 26) + 'a'));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, -shift);
    }

    public static void bruteForceDecrypt(String text) {
        System.out.println("Brute Force Decryption:");
        for (int i = 1; i < 26; i++) {
            String decrypted = decrypt(text, i);
            System.out.println("Shift " + i + ": " + decrypted);
        }
    }

    public static int guessKey(String cipherText) {
        int[] freq = new int[26];
        for (char ch : cipherText.toCharArray()) {
            if (Character.isLetter(ch)) {
                freq[Character.toLowerCase(ch) - 'a']++;
            }
        }

        int maxIndex = 0;
        for (int i = 1; i < 26; i++) {
            if (freq[i] > freq[maxIndex]) {
                maxIndex = i;
            }
        }

        // Assume the most frequent letter is 'e' (index 4)
        int guessedKey = (26 + maxIndex - 4) % 26;
        return guessedKey;
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage:");
            System.out.println("  -e <text> <shift>     Encrypt");
            System.out.println("  -d <text> <shift>     Decrypt");
            System.out.println("  -b <text>             Brute-force decrypt");
            System.out.println("  -g <text>             Guess key and decrypt");
            return;
        }

        String option = args[0];

        switch (option) {
            case "-e":
                if (args.length < 3) {
                    System.out.println("Missing shift for encryption.");
                    return;
                }
                String textToEncrypt = args[1];
                int shiftE = Integer.parseInt(args[2]);
                System.out.println("Encrypted: " + encrypt(textToEncrypt, shiftE));
                break;

            case "-d":
                if (args.length < 3) {
                    System.out.println("Missing shift for decryption.");
                    return;
                }
                String textToDecrypt = args[1];
                int shiftD = Integer.parseInt(args[2]);
                System.out.println("Decrypted: " + decrypt(textToDecrypt, shiftD));
                break;

            case "-b":
                String textToBrute = args[1];
                bruteForceDecrypt(textToBrute);
                break;

            case "-g":
                String cipher = args[1];
                int guessedKey = guessKey(cipher);
                String guessedText = decrypt(cipher, guessedKey);
                System.out.println("Guessed Key: " + guessedKey);
                System.out.println("Decrypted Text: " + guessedText);
                break;

            default:
                System.out.println("Unknown option: " + option);
        }
    }
}


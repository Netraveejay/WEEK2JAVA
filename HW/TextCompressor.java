import java.util.*;

public class TextCompressor {
    public static char[] uniqueChars(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (sb.indexOf("" + c) == -1) sb.append(c);
        }
        return sb.toString().toCharArray();
    }

    public static int[] frequencies(String text, char[] chars) {
        int[] freq = new int[chars.length];
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            for (int j = 0; j < chars.length; j++) if (chars[j] == c) freq[j]++;
        }
        return freq;
    }

    public static String[] createCodes(char[] chars, int[] freq) {
        String[] codes = new String[chars.length];
        for (int i = 0; i < chars.length; i++) codes[i] = Integer.toString(i, 2);
        return codes;
    }

    public static String compress(String text, char[] chars, String[] codes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            for (int j = 0; j < chars.length; j++) if (chars[j] == c) sb.append(codes[j]);
        }
        return sb.toString();
    }

    public static String decompress(String compressed, char[] chars, String[] codes) {
        StringBuilder sb = new StringBuilder();
        int idx = 0;
        while (idx < compressed.length()) {
            for (int j = 0; j < codes.length; j++) {
                if (compressed.startsWith(codes[j], idx)) {
                    sb.append(chars[j]);
                    idx += codes[j].length();
                    break;
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        char[] chars = uniqueChars(text);
        int[] freq = frequencies(text, chars);
        String[] codes = createCodes(chars, freq);
        String compressed = compress(text, chars, codes);
        String decompressed = decompress(compressed, chars, codes);
        System.out.println(text);
        System.out.println(compressed);
        System.out.println(decompressed);
    }
}

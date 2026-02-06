import java.io.*;
import java.util.*;
import java.nio.file.*;
import java.time.*;

public class P2 {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Usage: java P2 input.txt");
            return;
        }

        long startTime = System.nanoTime();

        
        List<String> lines = Files.readAllLines(Paths.get(args[0]));
        String allText = String.join("\n", lines);

       
        int charCount = allText.length();

        
        int newLineCount = lines.size();

        
        List<String> tokens = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split("\\s+");
            for (String t : parts) {
                if (!t.isEmpty()) tokens.add(t);
            }
        }

        int tokenCount = tokens.size();
        
        int palindromeCount = 0;
        for (String token : tokens) {
            String s = token.replaceAll("[^A-Za-z0-9]", "");
            if (s.length() > 1 && isPalindrome(s)) palindromeCount++;
        }

      
        Set<String> emojiSet = new HashSet<>(Arrays.asList(
            
            "😀","😁","😂","🤣","😃","😄","😅","😆","😉","😊","😋",
            "😎","😍","😘","😗","😙","😚","🙂","🤗","🤩","🤔","🤨",
            "😐","😑","😶","🙄","😏","😣","😥","😮","🤐","😯",
            "😪","😫","😴","😌","😛","😜","😝","🤤","😒","😓",
            "😔","😕","🙃","🤑","😲","☹️","🙁","😖","😞","😟",
           "😤","😢","😭","😦","😧","😨","😩","🤯","😬","😰",
            "😱","😳","🤪","😵","😡","😠","🤬","😷","🤒","🤕",
            "🤢","🤮","🤧","😇","🥳","🥺","🤠","🤡","🤥","🤫"
           
        ));

       
        int emoticonCount = 0;
       for (String token : tokens) {
            if (emojiSet.contains(token)) emoticonCount++;
        }

        
        int longest = 0, totalLen = 0;
        for (String token : tokens) {
            int len = token.length();
            if (len > longest) longest = len;
            totalLen += len;
        }
         double avgTokenSize = tokenCount == 0 ? 0 : (double) totalLen / tokenCount;

        long endTime = System.nanoTime();
        double sec = (endTime - startTime) / 1_000_000_000.0;

        
        System.out.println("Program start:");
        System.out.println("Total # Character count: " + charCount);
        System.out.println("Total # Palindrome found: " + palindromeCount);
        System.out.println("Total Number of tokens: " + tokenCount);
        System.out.println("Total Number of emoticon: " + emoticonCount);
        System.out.println("Total # of new line: " + newLineCount);
        System.out.printf("The longest token size: %d, average token size: %.2f\n", longest, avgTokenSize);
        System.out.printf("Total time to execute this program %.1fsecs\n", sec);
        System.out.println("Program terminated properly!");
    }

    static boolean isPalindrome(String s) {
        int n = s.length();
        for (int i = 0; i < n / 2; i++) {
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(n - 1 - i)))
                return false;
        }
       return true;
   }
}


import java.util.*;
import java.io.*;

public class FileProcessor{
    
     public static String toUpper(String line) {
        return line.toUpperCase();
    }

    public static String reverseWords(String line){
        String[] words = line.split(" ");
        StringBuilder res = new StringBuilder();

        for(String word : words){
            StringBuilder sb = new StringBuilder(word);
            res.append(sb.reverse()).append(" ");
        }
        return res.toString().trim();
    }

    public static int countWords(String line){
        if(line.isEmpty()) return 0;
        return line.split(" ").length;
    }

    public static int countVowels(String line,Map<Character, Integer> freq){
        if(line.isEmpty())return 0;
        int count = 0;
        line = line.toLowerCase();

        for(char c : line.toCharArray()){
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                freq.put(c,freq.getOrDefault(c, 0)+1);
                count++;
            }
        }
        return count;

    }
    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        int totalLines = 0;
        int totalWords = 0;
        int totalVowels = 0;

        HashMap<Character,Integer> map = new HashMap<>();

        try(
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
        ){
            String line;
            int lineNo = 1;
            while((line = br.readLine()) != null){
                    totalLines++;

                    String cleaned = line.trim();    

                    int wordCount = countWords(line);
                    totalWords += wordCount;

                    int vowelCount = countVowels(line, map);
                    totalVowels += vowelCount;

                    String upper = toUpper(line);

                    String reversed = reverseWords(upper);

                    //write to file 
                     bw.write("Line " + lineNo + ": " + reversed);
                    bw.newLine();
                    bw.write("Words: " + wordCount + ", Vowels: " + vowelCount);
                    bw.newLine();
                    bw.write("----------------------------------");
                    bw.newLine();
                    lineNo++;

            }
              //  Console Summary
            System.out.println("Total Lines: " + totalLines);
            System.out.println("Total Words: " + totalWords);
            System.out.println("Total Vowels: " + totalVowels);

            System.out.println("\nVowel Frequencies:");
            for (char c : map.keySet()) {
                System.out.println(c + ": " + map.get(c));
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
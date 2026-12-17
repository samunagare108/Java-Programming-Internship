
import java.io.*;
import java.util.*;

public class WordFrequency {

    public static void main(String[] args) {

        HashMap<String, Integer> frequency = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("input.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] words = line.toLowerCase().split("\\s+");

                for (String word : words) {
                    frequency.put(word,
                        frequency.getOrDefault(word, 0) + 1);
                }
            }

            br.close();

            FileWriter writer = new FileWriter("output.txt");

            for (String word : frequency.keySet()) {
                writer.write(word + " : " + frequency.get(word) + "\n");
            }

            writer.close();

            System.out.println("Word frequency saved to output.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}

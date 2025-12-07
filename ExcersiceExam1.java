import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class ExcersiceExam1 {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Användning: java ExcersiceExam1 <infil> <utfil>");
            return;
        }

        Path inputFile = Path.of(args[0]);
        Path outputFile = Path.of(args[1]);

        // --- Kontrollera att infilen finns ---
        if (!Files.exists(inputFile)) {
            System.err.println("Fel: infilen finns inte: " + inputFile);
            return;
        }

        // --- Kontrollera att utfilen INTE finns ---
        if (Files.exists(outputFile)) {
            System.err.println("Fel: utfilen får inte finnas: " + outputFile);
            return;
        }

        Map<String, Integer> wordCount = new HashMap<>();
        int totalWords = 0;

        // --- Läs in filen och räkna ord ---
        try (BufferedReader br = Files.newBufferedReader(inputFile)) {
            String line;

            while ((line = br.readLine()) != null) {

                // Splitta på icke-bokstäver
                String[] words = line.split(" ");

                for (String w : words) {
                    if (w.isBlank()) {
                        continue;
                    }

                    String word = w.toLowerCase();
                    totalWords++;

                    if (wordCount.containsKey(word)) {
                        wordCount.put(word, wordCount.get(word) + 1);
                    } else {
                        wordCount.put(word, 1);
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Kunde inte läsa infilen: " + e.getMessage());
            return;
        }

        // --- Räkna unika ord (utan streams) ---
        int uniqueWords = 0;
        for (String word : wordCount.keySet()) {
            if (wordCount.get(word) == 1) {
                uniqueWords++;
            }
        }

        // --- Datum och tid ---
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        String timeStamp = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        // --- Skriv resultat till utfil ---
        try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
            writer.write("Filename: " + inputFile.toAbsolutePath());
            writer.newLine();
            writer.write("Date: " + timestamp);
            writer.newLine();
            writer.write("Words processed: " + totalWords);
            writer.newLine();
            writer.write("Total unique words: " + uniqueWords);

        } catch (IOException e) {
            System.err.println("Kunde inte skriva utfil: " + e.getMessage());
        }
    }
}
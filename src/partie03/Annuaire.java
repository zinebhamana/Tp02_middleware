package partie03;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Annuaire {

    private Map<String, String> dictionary = new HashMap<>();

    public Annuaire(String fileName) {
        loadFromCSV(fileName);
    }

    // Charger le CSV
    private void loadFromCSV(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.err.println("[Annuaire] File not found: " + file.getAbsolutePath());
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    dictionary.put(parts[0].trim().toLowerCase(),
                                   parts[1].trim());
                }
            }
            System.out.println("[Annuaire] Dictionary loaded successfully from: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("[Annuaire] Error loading file: " + e.getMessage());
        }
    }

    // Rechercher une traduction
    public String search(String word) {
        if (word == null) return null;
        return dictionary.get(word.toLowerCase());
    }
}

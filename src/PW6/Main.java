package PW6;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String csvPath = "data.csv";
        String serPath = "entries.ser";

        CSVReader csvReader = new CSVReader(csvPath);

        try {
            csvReader.importData();
            System.out.println("Imported entries: " + csvReader.getNumberOfEntries());

            if (csvReader.getNumberOfEntries() > 0) {
                System.out.println("First entry: " + csvReader.getEntry(0));
            }

            SaveRestoreObjFromFile.saveToFile(serPath, csvReader.getEntries());

            @SuppressWarnings("unchecked")
            ArrayList<ArrayList<String>> restoredEntries =
                    (ArrayList<ArrayList<String>>) SaveRestoreObjFromFile.restoreFromFile(serPath);

            System.out.println("Restored entries: " + restoredEntries.size());
            System.out.println("Matches original: " + csvReader.getEntries().equals(restoredEntries));
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

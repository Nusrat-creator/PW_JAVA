package PW6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class CSVReader {
    private String fileName;
    private ArrayList<ArrayList<String>> entries;

    public CSVReader(String fileName) {
        this.fileName = fileName;
        this.entries = new ArrayList<>();
    }

    public void importData() throws IOException {
        entries.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                ArrayList<String> entry = new ArrayList<>();
                entry.addAll(Arrays.asList(values));
                entries.add(entry);
            }
        }
    }

    public int getNumberOfEntries() {
        return entries.size();
    }

    public ArrayList<String> getEntry(int i) {
        return entries.get(i);
    }

    public ArrayList<ArrayList<String>> getEntries() {
        return entries;
    }
}

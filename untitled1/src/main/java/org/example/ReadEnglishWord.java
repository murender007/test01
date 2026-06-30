package org.example;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class ReadEnglishWord extends ReadWord {
    private String filePath;

    public ReadEnglishWord(String path) {
        this.filePath = path;
    }

    @Override
    public String readWord() {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append(" ");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }
}

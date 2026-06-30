package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadEnglishWord extends ReadWord {
    private final String filePath;

    public ReadEnglishWord(String path) {
        this.filePath = path;
    }

    @Override
    public String readWord() {
        try {
            // Java 17: 直接读取整个文件为字符串，避免逐行拼接的开销
            return Files.readString(Path.of(filePath)).replace('\n', ' ').trim() + " ";
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }
}

package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadEnglishWord extends ReadWord {
    private final String filePath;
    // 缓存文件内容，避免装饰器链中多次重复读取磁盘
    private String cachedContent;

    public ReadEnglishWord(String path) {
        this.filePath = path;
    }

    @Override
    public String readWord() {
        if (cachedContent != null) {
            return cachedContent;
        }
        try {
            // Java 17: 直接读取整个文件为字符串，避免逐行拼接的开销
            cachedContent = Files.readString(Path.of(filePath)).replace('\n', ' ').trim() + " ";
        } catch (IOException e) {
            e.printStackTrace();
            cachedContent = "";
        }
        return cachedContent;
    }
}

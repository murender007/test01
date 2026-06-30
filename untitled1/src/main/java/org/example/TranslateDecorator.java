package org.example;

import java.util.HashMap;
import java.util.Map;

public class TranslateDecorator extends WordDecorator {
    private static Map<String, String> dict;

    static {
        dict = new HashMap<>();
        dict.put("hello", "你好");
        dict.put("world", "世界");
        dict.put("java", "爪哇");
    }

    public TranslateDecorator(ReadWord readWord) {
        super(readWord);
    }

    @Override
    public String readWord() {
        String content = readWord.readWord();
        for (Map.Entry<String, String> entry : dict.entrySet()) {
            content = content.replace(entry.getKey(), entry.getValue());
        }
        return content;
    }
}

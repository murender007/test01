package org.example;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TranslateDecorator extends WordDecorator {
    // 不可变 Map，线程安全且查找效率与 HashMap 相当
    private static final Map<String, String> dict = Map.of(
            "hello", "你好",
            "world", "世界",
            "java", "爪哇"
    );

    // 预编译正则，匹配所有词典 key，避免每次调用重复编译
    private static final Pattern PATTERN = Pattern.compile(
            String.join("|", dict.keySet())
    );

    public TranslateDecorator(ReadWord readWord) {
        super(readWord);
    }

    @Override
    public String readWord() {
        String content = readWord.readWord();
        Matcher matcher = PATTERN.matcher(content);
        StringBuilder sb = new StringBuilder();
        // 单次遍历完成所有替换，避免多次全字符串扫描
        while (matcher.find()) {
            matcher.appendReplacement(sb, dict.get(matcher.group()));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}

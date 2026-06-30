package org.example;

public class SplitDecorator extends WordDecorator {
    public SplitDecorator(ReadWord readWord) {
        super(readWord);
    }

    @Override
    public String readWord() {
        String content = readWord.readWord();
        // 将空格分隔文本转为数组拼接分隔符
        String[] words = content.split(" ");
        return String.join(" | ", words);
    }
}

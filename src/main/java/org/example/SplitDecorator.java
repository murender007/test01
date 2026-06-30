package org.example;

public class SplitDecorator extends WordDecorator {
    public SplitDecorator(ReadWord readWord) {
        super(readWord);
    }

    @Override
    public String readWord() {
        String content = readWord.readWord();
        // 直接替换空格为分隔符，避免 split 的正则开销和中间数组分配
        return content.replace(" ", " | ");
    }
}

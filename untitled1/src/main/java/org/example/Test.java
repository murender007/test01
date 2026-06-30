package org.example;

public class Test {
    public static void main(String[] args) {
        // 1. 原始读取器
        ReadWord rawReader = new ReadEnglishWord("word.txt");
        System.out.println("原始文本：" + rawReader.readWord());

        // 2. 叠加分词装饰
        ReadWord splitReader = new SplitDecorator(rawReader);
        System.out.println("分词后：" + splitReader.readWord());

        // 3. 叠加分词+翻译双重装饰
        ReadWord fullReader = new TranslateDecorator(splitReader);
        System.out.println("分词+翻译：" + fullReader.readWord());
    }
}

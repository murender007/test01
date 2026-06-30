package org.example;

public abstract class WordDecorator extends ReadWord {
    protected ReadWord readWord;

    public WordDecorator(ReadWord readWord) {
        this.readWord = readWord;
    }
}

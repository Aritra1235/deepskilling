package com.aritra;

public class WordDocument implements Document {
    @Override
    public String getDocumentType() {
        return "Word Document";
    }

    @Override
    public void open() {
        System.out.println("Opening a Word document.");
    }
}

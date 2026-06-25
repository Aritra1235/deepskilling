package com.aritra;

public class PdfDocument implements Document {
    @Override
    public String getDocumentType() {
        return "PDF Document";
    }

    @Override
    public void open() {
        System.out.println("Opening a PDF document.");
    }
}

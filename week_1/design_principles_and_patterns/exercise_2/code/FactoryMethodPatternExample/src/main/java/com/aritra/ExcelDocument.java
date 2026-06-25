package com.aritra;

public class ExcelDocument implements Document {
    @Override
    public String getDocumentType() {
        return "Excel Document";
    }

    @Override
    public void open() {
        System.out.println("Opening an Excel document.");
    }
}

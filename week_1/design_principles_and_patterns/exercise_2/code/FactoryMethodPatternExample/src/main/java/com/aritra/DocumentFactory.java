package com.aritra;

public abstract class DocumentFactory {
    public abstract Document createDocument();

    public void displayCreatedDocument() {
        Document document = createDocument();
        System.out.println("Created: " + document.getDocumentType());
        document.open();
    }
}

package com.aritra;

public class FactoryMethodTest {
    private FactoryMethodTest() {
    }

    public static void run() {
        DocumentFactory[] factories = {
                new WordDocumentFactory(),
                new PdfDocumentFactory(),
                new ExcelDocumentFactory()
        };

        for (DocumentFactory factory : factories) {
            factory.displayCreatedDocument();
            System.out.println();
        }
    }
}

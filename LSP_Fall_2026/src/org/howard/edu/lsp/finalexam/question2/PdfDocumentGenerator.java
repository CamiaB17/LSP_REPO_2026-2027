package org.howard.edu.lsp.finalexam.question2;

public class PdfDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Pdf document.
     *
     * @return a new PdfDocument
     */
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}
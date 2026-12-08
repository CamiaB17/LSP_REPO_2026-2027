package org.howard.edu.lsp.finalexam.question2;

public class PdfDocument implements Document {

    /**
     * Generates a PDF document.
     *
     * @return the PDF generation message
     */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}
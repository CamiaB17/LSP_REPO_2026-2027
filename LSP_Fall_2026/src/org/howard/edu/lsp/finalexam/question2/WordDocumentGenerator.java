package org.howard.edu.lsp.finalexam.question2;

public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Word document.
     *
     * @return a new WordDocument
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
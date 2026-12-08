package org.howard.edu.lsp.finalexam.question2;

public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Text document.
     *
     * @return a new TextDocument
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
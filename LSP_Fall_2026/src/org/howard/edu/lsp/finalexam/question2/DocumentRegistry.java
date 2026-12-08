package org.howard.edu.lsp.finalexam.question2;

public class DocumentRegistry {

    private static final DocumentRegistry INSTANCE = new DocumentRegistry();

    private int documentCount = 0;

    /** Private constructor prevents other classes from creating registries. */
    private DocumentRegistry() {
    }

    /**
     * Returns the single shared registry instance.
     *
     * @return the one and only DocumentRegistry
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /** Records one successfully generated document. */
    public void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the application-wide number of generated documents.
     *
     * @return the total document count
     */
    public int getDocumentCount() {
        return documentCount;
    }
}
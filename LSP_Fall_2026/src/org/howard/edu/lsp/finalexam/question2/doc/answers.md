# Question 2 – Answers

## Part C – Design Explanation and Justification

### Patterns Used and How They Are Demonstrated
**1. Factory Method (document creation)**
- `Document` is the product interface, and `PdfDocument`, `WordDocument` and `TextDocument` are the concrete products.
- `DocumentGenerator` is the abstract creator. It declares the abstract factory method `createDocument()` and uses it inside `generate()`.
- `PdfDocumentGenerator`, `WordDocumentGenerator` and `TextDocumentGenerator` are the concrete creators. Each overrides `createDocument()` to return its own document type.

**2. Singleton (shared registry)**
- `DocumentRegistry` has a private constructor, a `private static final INSTANCE`, and a public `getInstance()` method.
- Application code cannot call `new DocumentRegistry()`, so exactly one registry exists.

### Justification of Design Choices
- The original `generate(String type)` used an if/else chain, so each new type meant editing existing code. With Factory Method, creation logic moves into subclasses, and new types are added by adding classes only. This removes the conditional logic and separates document creation from the code that uses documents.
- The original gave every `DocumentGenerator` its own `DocumentRegistry`, which caused the wrong counts (2 and 1). Singleton guarantees a single registry, so every generator reports the same application-wide count (3 and 3).
- `generate()` calls `recordDocument()` only after `document.generate()` returns, so each successful generation increments the count exactly once and a failure does not increment it.

### How the Patterns Work Together
Factory Method decides which `Document` is created, and Singleton decides where the result is counted. `DocumentGenerator.generate()` ties them together: it calls the factory method to get a `Document`, generates it, then records it through `DocumentRegistry.getInstance()`. Because every concrete creator inherits this method, all creators share one registry without any creator knowing about the others.

## Part D – Requirements Evolution (HTML and CSV)

**Classes to add:**
- `HtmlDocument implements Document`, whose `generate()` returns `"Generating HTML document"`.
- `CsvDocument implements Document`, whose `generate()` returns `"Generating CSV document"`.
- `HtmlDocumentGenerator extends DocumentGenerator`, overriding `createDocument()` to return `new HtmlDocument()`.
- `CsvDocumentGenerator extends DocumentGenerator`, overriding `createDocument()` to return `new CsvDocument()`.

**Classes to modify:** none. `DocumentGenerator`, `Document`, the existing concrete classes and `DocumentRegistry` stay unchanged.

**Shared registry:** the new generators inherit `generate()` from `DocumentGenerator`, which already records through `DocumentRegistry.getInstance()`, so they share the same registry automatically.

**Tests:** add test methods for HTML and CSV generation to `DocumentGeneratorTest`.
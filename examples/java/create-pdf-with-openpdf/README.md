# Create a PDF with OpenPDF

Writes a price list as a PDF: a title, a table with a head row that repeats on each page, numbers aligned to the right, and page numbers.

The page with every step explained: [Create a PDF in Java: Text, Table, Chapters, Page Numbers](https://techiworks.com/create-pdf-java-using-itext/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| `openpdf` | 4.0.1 |

## How to start it

You need: Java 25 (JDK) and Maven.

Start in this folder:

```text
mvn compile exec:java
```

The program writes price-list.pdf into this folder. Open it with any PDF reader.

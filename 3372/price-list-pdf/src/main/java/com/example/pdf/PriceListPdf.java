package com.example.pdf;

import java.awt.Color;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.HeaderFooter;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

public class PriceListPdf {

    record Item(String name, int stock, String price) { }

    public static void main(String[] args) throws IOException {
        List<Item> items = List.of(new Item("Desk lamp", 14, "24.90"),
                new Item("Chair", 3, "119.00"), new Item("Notebook, 200 pages", 250, "3.50"));
        try (OutputStream out = Files.newOutputStream(Path.of("price-list.pdf"))) {
            write(items, out);
        }
    }

    static void write(List<Item> items, OutputStream out) {
        Document document = new Document(PageSize.A4, 50, 50, 60, 60);
        PdfWriter.getInstance(document, out);
        HeaderFooter footer = new HeaderFooter(new Phrase("Page "), true);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.setFooter(footer);
        document.open();
        document.add(new Paragraph("Price list", new Font(Font.HELVETICA, 18, Font.BOLD)));
        document.add(createTable(items));
        document.close();
    }

    static PdfPTable createTable(List<Item> items) {
        PdfPTable table = new PdfPTable(new float[] {5, 2, 2});
        table.setWidthPercentage(100);
        table.setSpacingBefore(12);
        table.setHeaderRows(1);
        for (String title : List.of("Product", "In stock", "Price")) {
            PdfPCell cell = new PdfPCell(new Phrase(title));
            cell.setBackgroundColor(new Color(220, 230, 245));
            cell.setPadding(6);
            table.addCell(cell);
        }
        for (Item item : items) {
            table.addCell(item.name());
            table.addCell(right(String.valueOf(item.stock())));
            table.addCell(right(item.price()));
        }
        return table;
    }

    static PdfPCell right(String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        return cell;
    }
}

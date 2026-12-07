package com.jmgr.first.service;

import com.jmgr.first.model.GreetingResponse;
import jakarta.enterprise.context.ApplicationScoped;
import org.openpdf.text.Document;
import org.openpdf.text.DocumentException;
import org.openpdf.text.Font;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

@ApplicationScoped
public class GreetingPdfService {

    public byte[] createGreetingPdf(GreetingResponse greetingResponse) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, output);
            document.open();

            Font titleFont = new Font(Font.HELVETICA, 20, Font.BOLD, new Color(31, 78, 121));
            Font headerFont = new Font(Font.HELVETICA, 11, Font.BOLD, Color.WHITE);
            Font valueFont = new Font(Font.HELVETICA, 11, Font.NORMAL, new Color(55, 65, 81));

            document.add(new Paragraph("Greeting response", titleFont));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1, 2});
            addHeaderCell(table, "Field", headerFont);
            addHeaderCell(table, "Value", headerFont);
            addValueRow(table, "Name", greetingResponse.getName(), valueFont);
            addValueRow(table, "Age", Integer.toString(greetingResponse.getAge()), valueFont);
            addValueRow(table, "Message", greetingResponse.getMessage(), valueFont);
            document.add(table);
            document.close();
            return output.toByteArray();
        } catch (DocumentException exception) {
            throw new IllegalStateException("No se pudo generar el PDF", exception);
        } finally {
            if (document.isOpen()) {
                document.close();
            }
        }
    }

    private void addHeaderCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(new Color(31, 78, 121));
        cell.setPadding(8);
        table.addCell(cell);
    }

    private void addValueRow(PdfPTable table, String label, String value, Font font) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, font));
        labelCell.setBackgroundColor(new Color(219, 234, 254));
        labelCell.setPadding(8);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value, font));
        valueCell.setPadding(8);
        table.addCell(valueCell);
    }
}

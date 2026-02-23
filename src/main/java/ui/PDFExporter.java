package ui;

/**
 * Exporter for generating PDF reports with article statistics.
 * <p>
 * This class generates PDF files containing statistics about articles
 * and search keywords, including:
 * <ul>
 *   <li>Count of articles per category</li>
 *   <li>Search frequency for each keyword</li>
 * </ul>
 * The generated PDFs support Greek text rendering using Arial font.
 * </p>
 *
 * @author panos
 * @version 1.0
 * @see ArticleDAO
 */
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

import java.io.File;
import java.util.Map;

public class PDFExporter {

    /** Data Access Object for retrieving article statistics. */
    private dao.ArticleDAO dao = new dao.ArticleDAO();

    /**
     * Exports article and search statistics to a PDF file.
     *
     * Generates a PDF report containing:
     * <ul>
     *   <li>A title "WikiViewer Statistics"</li>
     *   <li>Articles per category with counts</li>
     *   <li>Keyword search frequency statistics</li>
     * </ul>
     *
     * The PDF is saved with the specified filename in the current directory.
     *
     * @param filename the name of the PDF file to create
     */
    public void exportStats(String filename) {
        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            // Load font (supports Greek)
            try (PDPageContentStream content = new PDPageContentStream(doc, page)) {
                // Load font (supports Greek)
                PDType0Font font = PDType0Font.load(doc, new File("C:/Windows/Fonts/arial.ttf"));
                
                int y = 750;
                
                // Title
                content.beginText();
                content.setFont(font, 16);
                content.newLineAtOffset(50, y);
                content.showText("WikiViewer Statistics");
                content.endText();
                
                y -= 40;
                
                // =========================
                // CATEGORY STATS
                // =========================
                Map<String, Integer> categoryStats = dao.getArticlesPerCategory();
                
                content.beginText();
                content.setFont(font, 14);
                content.newLineAtOffset(50, y);
                content.showText("Articles per Category:");
                content.endText();
                
                y -= 25;
                
                content.setFont(font, 12);
                
                for (Map.Entry<String, Integer> entry : categoryStats.entrySet()) {
                    content.beginText();
                    content.newLineAtOffset(60, y);
                    content.showText(entry.getKey() + " : " + entry.getValue());
                    content.endText();
                    y -= 20;
                }
                
                y -= 20;
                
                // =========================
                // KEYWORD STATS
                // =========================
                Map<String, Integer> keywordStats = dao.getKeywordStats();
                
                content.beginText();
                content.setFont(font, 14);
                content.newLineAtOffset(50, y);
                content.showText("Keyword Search Frequency:");
                content.endText();
                
                y -= 25;
                
                content.setFont(font, 12);
                
                for (Map.Entry<String, Integer> entry : keywordStats.entrySet()) {
                    content.beginText();
                    content.newLineAtOffset(60, y);
                    content.showText(entry.getKey() + " : " + entry.getValue());
                    content.endText();
                    y -= 20;
                }
            }
            doc.save(filename);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

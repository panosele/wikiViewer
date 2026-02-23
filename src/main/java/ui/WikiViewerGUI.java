package ui;

/**
 * Main GUI window for the WikiViewer application.
 * <p>
 * Provides a tabbed interface with three main features:
 * <ul>
 *   <li><b>Search & Save:</b> Search Wikipedia and save articles to the local database</li>
 *   <li><b>View/Edit:</b> View stored articles and edit their categories, comments, and ratings</li>
 *   <li><b>Statistics:</b> View article and search statistics, and export them to PDF</li>
 * </ul>
 * Uses Swing components including JTabbedPane, JTable, JList, and dialogs for user interaction.
 * </p>
 *
 * @author panos
 * @version 1.0
 * @see WikiService
 * @see ArticleDAO
 * @see ArticleTableModel
 * @see PDFExporter
 */
import dao.ArticleDAO;
import service.WikiService;
import model.Article;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class WikiViewerGUI extends JFrame {

    /** Service for searching Wikipedia. */
    private final WikiService wikiService;
    /** Data Access Object for article operations. */
    private final ArticleDAO articleDAO;

    // ========== Components for Search & Save Tab ==========
    /** Text field for entering search keywords. */
    private JTextField searchField;
    /** Button to initiate article search. */
    private JButton searchButton;
    /** List display for search results. */
    private JList<Article> resultList;
    /** Model for the search results list. */
    private DefaultListModel<Article> listModel;
    /** Button to save selected article to database. */
    private JButton saveButton;

    // ========== Components for View/Edit Tab ==========
    /** Table for displaying articles. */
    private JTable articleTable;
    /** Model for the article table. */
    private ArticleTableModel tableModel;
    /** Button to update article (legacy). */
    // ========== Components for Statistics Tab ==========
    /** Button to display statistics. */
    /** Button to export statistics as PDF. */
    /**
     * Constructs the WikiViewer GUI window.
     * <p>
     * Initializes all UI components, sets up the tabbed interface with three tabs,
     * and configures event listeners for user interactions.
     * </p>
     */
    public WikiViewerGUI() {
        super("WikiViewer");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        wikiService = new WikiService();
        articleDAO = new ArticleDAO();

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Search & Save", createSearchTab());
        tabs.addTab("View / Edit", createViewTab());
        tabs.addTab("Statistics", createStatsTab());

        add(tabs, BorderLayout.CENTER);
    }

    /**
     * Creates the Search & Save tab.
     * <p>
     * Provides a search interface for querying Wikipedia and a list to display
     * results.
     * Users can double-click results to view details or select and save articles to
     * the database.
     * </p>
     *
     * @return a {@link JPanel} containing the search interface
     */
    private JPanel createSearchTab() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel top = new JPanel();
        searchField = new JTextField(30);
        searchButton = new JButton("Search");
        top.add(searchField);
        top.add(searchButton);
        panel.add(top, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        resultList = new JList<>(listModel);
        panel.add(new JScrollPane(resultList), BorderLayout.CENTER);

        resultList.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    Article selected = resultList.getSelectedValue();
                    if (selected == null)
                        return;

                    // 🔍 Check if exists in DB
                    Article stored = articleDAO.findByTitle(selected.getTitle());

                    Article toShow = (stored != null) ? stored : selected;

                    showArticleDialog(toShow);
                }
            }
        });
        saveButton = new JButton("Save Selected Article");
        panel.add(saveButton, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchArticles());
        saveButton.addActionListener(e -> saveSelectedArticle());

        return panel;
    }

    /**
     * Creates the View/Edit tab.
     * <p>
     * Displays all stored articles in an editable table. Users can double-click
     * articles
     * to view full snippets and edit category, comments, and rating fields.
     * Changes are saved automatically to the database.
     * </p>
     *
     * @return a {@link JPanel} containing the article table
     */
    private JPanel createViewTab() {
        JPanel panel = new JPanel(new BorderLayout());

        // Initialize table with DAO data
        tableModel = new ArticleTableModel(articleDAO.getAllArticles());
        articleTable = new JTable(tableModel);
        panel.add(new JScrollPane(articleTable), BorderLayout.CENTER);

        articleTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = articleTable.rowAtPoint(evt.getPoint());
                    if (row >= 0) {
                        Article a = tableModel.getArticleAt(row);

                        JTextArea textArea = new JTextArea(a.getSnippet());
                        textArea.setLineWrap(true);
                        textArea.setWrapStyleWord(true);
                        textArea.setEditable(false);

                        JScrollPane scrollPane = new JScrollPane(textArea);
                        scrollPane.setPreferredSize(new Dimension(500, 300));

                        JOptionPane.showMessageDialog(
                                null,
                                scrollPane,
                                "Full Snippet for " + a.getTitle(),
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        // TableModelListener: save edits immediately
        articleTable.getModel().addTableModelListener(e -> {
            int row = e.getFirstRow();
            int col = e.getColumn();

            // Only update editable columns: Category=4, Comments=5, Rating=6
            if (col == 4 || col == 5 || col == 6) {
                Article a = tableModel.getArticleAt(row);
                articleDAO.updateArticle(a); // save changes to DB immediately
                tableModel.fireTableRowsUpdated(row, row); // refresh row visually
            }
        });
        return panel;
    }

    /**
     * Creates the Statistics tab.
     * <p>
     * Provides buttons to display statistics about articles and search keywords,
     * and to export the statistics as a PDF file.
     * </p>
     *
     * @return a {@link JPanel} containing statistics controls
     */
    private JPanel createStatsTab() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton statsButton = new JButton("Show Articles per Category");
        JButton exportPDFButton = new JButton("Export PDF");

        panel.add(statsButton);
        panel.add(exportPDFButton);

        statsButton.addActionListener(e -> showStats());
        exportPDFButton.addActionListener(e -> exportPDF());

        return panel;
    }

    /**
     * Displays article and keyword statistics in a message dialog.
     * <p>
     * Shows the count of articles per category and the frequency of searched
     * keywords.
     * </p>
     */
    private void showStats() {

        Map<String, Integer> categoryStats = articleDAO.getArticlesPerCategory();
        Map<String, Integer> keywordStats = articleDAO.getKeywordStats();

        StringBuilder sb = new StringBuilder();

        sb.append("=== Articles per Category ===\n");
        categoryStats.forEach((cat, cnt) -> sb.append(cat).append(" : ").append(cnt).append("\n"));

        sb.append("\n=== Keyword Search Frequency ===\n");
        keywordStats.forEach((key, cnt) -> sb.append(key).append(" : ").append(cnt).append("\n"));

        JOptionPane.showMessageDialog(this, sb.toString(),
                "Statistics",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Exports statistics to a PDF file.
     * <p>
     * Creates a PDF report containing article and keyword statistics.
     * Displays a confirmation message upon successful export.
     * </p>
     */
    private void exportPDF() {
        PDFExporter exporter = new PDFExporter();
        String filename = "WikiStats.pdf";
        exporter.exportStats(filename);
        JOptionPane.showMessageDialog(this, "PDF exported as " + filename);
    }

    /**
     * Displays detailed information about an article in a dialog window.
     * <p>
     * Shows the article's title, snippet, timestamp, category, comments, and rating
     * in a read-only text area.
     * </p>
     *
     * @param a the {@link Article} to display
     */
    private void showArticleDialog(Article a) {
        JTextArea textArea = new JTextArea(
                "Title: " + a.getTitle() + "\n\n" +
                        "Snippet:\n" + a.getSnippet() + "\n\n" +
                        "Timestamp: " + a.getTimestamp() + "\n\n" +
                        "Category: " + a.getCategory() + "\n" +
                        "Comments: " + a.getComments() + "\n" +
                        "Rating: " + a.getRating());

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));

        JOptionPane.showMessageDialog(this, scrollPane,
                "Article Details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Searches Wikipedia for articles matching the user's keyword input.
     * <p>
     * Records the search keyword in the database for statistical purposes,
     * then retrieves and displays matching articles in the result list.
     * Shows error messages if the search fails.
     * </p>
     */
    private void searchArticles() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty())
            return;
        articleDAO.saveKeyword(keyword);
        listModel.clear();
        try {
            List<Article> articles = wikiService.searchArticles(keyword);
            articles.forEach(listModel::addElement);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    /**
     * Saves the selected article from the search results to the database.
     * <p>
     * Persists the article and updates the View/Edit table to include the new
     * article.
     * Displays a confirmation message upon successful save.
     * </p>
     */
    private void saveSelectedArticle() {
        Article selected = resultList.getSelectedValue();
        if (selected == null)
            return;

        articleDAO.saveArticle(selected);
        JOptionPane.showMessageDialog(this, "Saved to database!");
        tableModel.setArticles(articleDAO.getAllArticles());
    }
}

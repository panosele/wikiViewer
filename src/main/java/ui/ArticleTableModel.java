/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 * Table model for displaying and editing articles in a Swing JTable.
 * <p>
 * This custom table model extends AbstractTableModel to display article data
 * with columns for ID, title, snippet, timestamp, category, comments, and rating.
 * The category, comments, and rating columns are editable.
 * </p>
 *
 * @author panos
 * @version 1.0
 * @see Article
 * @see javax.swing.JTable
 */
import model.Article;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ArticleTableModel extends AbstractTableModel {

    /** Column names displayed in the table. */
    private final String[] columnNames = { "ID", "Title", "Snippet", "Timestamp", "Category", "Comments", "Rating" };
    /** The list of articles to display in the table. */
    private List<Article> articles;

    /**
     * Constructs an ArticleTableModel with the given list of articles.
     *
     * @param articles the {@link List} of {@link Article} objects to display
     */
    public ArticleTableModel(List<Article> articles) {
        this.articles = articles;
    }

    /**
     * Gets the number of rows (articles) in the table.
     *
     * @return the number of rows
     */
    @Override
    public int getRowCount() {
        return articles.size();
    }

    /**
     * Gets the number of columns in the table.
     *
     * @return the number of columns
     */
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    /**
     * Gets the value at the specified table cell.
     *
     * @param rowIndex    the row index
     * @param columnIndex the column index
     * @return the value at the cell, or null if invalid indices
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Article a = articles.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> a.getId();
            case 1 -> a.getTitle();
            case 2 -> a.getSnippet();
            case 3 -> a.getTimestamp();
            case 4 -> a.getCategory();
            case 5 -> a.getComments();
            case 6 -> a.getRating();
            default -> null;
        };
    }

    /**
     * Gets the name of the column at the specified index.
     *
     * @param column the column index
     * @return the column name
     */
    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    /**
     * Determines if a cell is editable.
     * <p>
     * Only the category (column 4), comments (column 5), and rating (column 6)
     * columns are editable.
     * </p>
     *
     * @param rowIndex    the row index
     * @param columnIndex the column index
     * @return true if the cell is editable, false otherwise
     */
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        // μόνο Category, Comments, Rating editable
        return columnIndex == 4 || columnIndex == 5 || columnIndex == 6;
    }

    /**
     * Sets the value of a cell in the table.
     * <p>
     * Updates the Article object with the new value and fires a table update event.
     * Rating values are parsed as integers; invalid values default to 0.
     * </p>
     *
     * @param aValue      the new value
     * @param rowIndex    the row index
     * @param columnIndex the column index
     */
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Article a = articles.get(rowIndex);
        switch (columnIndex) {
            case 4 -> a.setCategory(aValue.toString());
            case 5 -> a.setComments(aValue.toString());
            case 6 -> {
                try {
                    a.setRating(Integer.parseInt(aValue.toString()));
                } catch (Exception e) {
                    a.setRating(0);
                }
            }
        }
        fireTableCellUpdated(rowIndex, columnIndex);
    }

    /**
     * Gets the Article at the specified row index.
     *
     * @param rowIndex the row index
     * @return the {@link Article} at the row
     */
    public Article getArticleAt(int rowIndex) {
        return articles.get(rowIndex);
    }

    /**
     * Sets the articles to display in the table.
     * <p>
     * Replaces the current article list and fires a table data changed event
     * to refresh the display.
     * </p>
     *
     * @param articles the new {@link List} of {@link Article} objects
     */
    public void setArticles(List<Article> articles) {
        this.articles = articles;
        fireTableDataChanged();
    }
}

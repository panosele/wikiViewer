package dao;

/**
 * Data Access Object (DAO) for Article operations.
 * <p>
 * This class handles all database operations related to articles, including:
 * <ul>
 *   <li>Saving new articles to the database</li>
 *   <li>Retrieving articles with various filters and statistics</li>
 *   <li>Updating existing article information</li>
 *   <li>Managing search keywords and generating statistics</li>
 * </ul>
 * </p>
 *
 * @author panos
 * @version 1.0
 * @see Article
 * @see Database
 */
import model.Article;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ArticleDAO {

    /**
     * Saves a new article to the database.
     * <p>
     * Inserts a new record into the ARTICLES table with all article details.
     * The database assigns the ID automatically using an identity column.
     * </p>
     *
     * @param article the {@link Article} object containing the article details to
     *                save
     * @see Article
     */
    public void saveArticle(Article article) {
        String sql = "INSERT INTO ARTICLES (TITLE, SNIPPET, TIMESTAMP, CATEGORY, COMMENTS, RATING) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, article.getTitle());
            ps.setString(2, article.getSnippet());
            ps.setString(3, article.getTimestamp());
            ps.setString(4, article.getCategory());
            ps.setString(5, article.getComments());
            ps.setInt(6, article.getRating());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all articles from the database.
     * <p>
     * Fetches all stored articles with their complete information from the ARTICLES
     * table.
     * Returns an empty list if no articles are found or if a database error occurs.
     * </p>
     *
     * @return a {@link List} of all {@link Article} objects in the database
     */
    public List<Article> getAllArticles() {
        List<Article> list = new ArrayList<>();
        String sql = "SELECT * FROM ARTICLES";
        try (Connection conn = Database.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Article a = new Article(
                        rs.getInt("ID"),
                        rs.getString("TITLE"),
                        rs.getString("SNIPPET"),
                        rs.getString("TIMESTAMP"),
                        rs.getString("CATEGORY"),
                        rs.getString("COMMENTS"),
                        rs.getInt("RATING"));
                list.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Updates an existing article in the database.
     * <p>
     * Modifies the category, comments, and rating of an article identified by its
     * ID.
     * Other fields (title, snippet, timestamp) are not updated.
     * </p>
     *
     * @param article the {@link Article} object containing the updated information
     * @see Article
     */
    public void updateArticle(Article article) {
        String sql = "UPDATE ARTICLES SET CATEGORY=?, COMMENTS=?, RATING=? WHERE ID=?";
        try (Connection conn = Database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, article.getCategory());
            ps.setString(2, article.getComments());
            ps.setInt(3, article.getRating());
            ps.setInt(4, article.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves the count of articles grouped by category.
     * <p>
     * Queries the database to get statistics on how many articles exist in each
     * category.
     * Articles with null or empty categories are grouped as "Uncategorized".
     * </p>
     *
     * @return a {@link Map} where keys are category names and values are article
     *         counts
     */
    public Map<String, Integer> getArticlesPerCategory() {
        Map<String, Integer> map = new HashMap<>();
        String sql = "SELECT CATEGORY, COUNT(*) AS CNT FROM ARTICLES GROUP BY CATEGORY";
        try (Connection conn = Database.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String cat = rs.getString("CATEGORY");
                int cnt = rs.getInt("CNT");
                if (cat == null || cat.isBlank())
                    cat = "Uncategorized";
                map.put(cat, cnt);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

    /**
     * Retrieves keyword search statistics.
     * <p>
     * Queries the database to count how many times each keyword was searched.
     * Useful for analyzing user search patterns and popular topics.
     * </p>
     *
     * @return a {@link Map} where keys are keywords and values are search counts
     */
    public Map<String, Integer> getKeywordStats() {
        Map<String, Integer> map = new HashMap<>();

        String sql = "SELECT KEYWORD, COUNT(*) AS CNT FROM SEARCH_KEYWORDS GROUP BY KEYWORD";

        try (Connection conn = Database.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                map.put(rs.getString("KEYWORD"), rs.getInt("CNT"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }

    /**
     * Finds an article by its title.
     * <p>
     * Searches the database for an article with an exact title match.
     * Returns null if no article with the specified title is found.
     * </p>
     *
     * @param title the title to search for
     * @return the {@link Article} with the specified title, or null if not found
     */
    public Article findByTitle(String title) {
        String sql = "SELECT * FROM ARTICLES WHERE TITLE = ?";
        try (Connection conn = Database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Article(
                        rs.getInt("ID"),
                        rs.getString("TITLE"),
                        rs.getString("SNIPPET"),
                        rs.getString("TIMESTAMP"),
                        rs.getString("CATEGORY"),
                        rs.getString("COMMENTS"),
                        rs.getInt("RATING"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Saves a search keyword to the database.
     * <p>
     * Records a keyword that was used in a search query for statistical purposes.
     * This helps track which topics are most frequently searched by users.
     * </p>
     *
     * @param keyword the search keyword to record
     */
    public void saveKeyword(String keyword) {
        String sql = "INSERT INTO SEARCH_KEYWORDS (KEYWORD) VALUES (?)";
        try (Connection conn = Database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, keyword);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

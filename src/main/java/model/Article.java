package model;

/**
 * Represents a Wikipedia article.
 * <p>
 * This class encapsulates article data including title, snippet, timestamp,
 * category, user comments, and rating. Articles can be retrieved from Wikipedia
 * or loaded from the local database.
 * </p>
 *
 * @author panos
 * @version 1.0
 */
public class Article {
    /** The unique identifier for the article in the database. */
    private int id;
    /** The title of the article. */
    private String title;
    /** A brief excerpt or summary of the article content. */
    private String snippet;
    /** The timestamp when the article was retrieved or created. */
    private String timestamp;
    /** The category to which this article belongs. */
    private String category;
    /** User comments or notes about the article. */
    private String comments;
    /** User rating of the article (typically 0-5 or similar scale). */
    private int rating;

    /**
     * Constructs an Article with basic information (for new articles).
     * <p>
     * Initializes category as empty, comments as empty, and rating as 0.
     * The ID is not set and will be assigned by the database.
     * </p>
     *
     * @param title     the article title
     * @param snippet   a brief excerpt of the article
     * @param timestamp the creation or retrieval timestamp
     */
    public Article(String title, String snippet, String timestamp) {
        this.title = title;
        this.snippet = snippet;
        this.timestamp = timestamp;
        this.category = "";
        this.comments = "";
        this.rating = 0;
    }

    /**
     * Constructs an Article with complete information (for database retrieval).
     * <p>
     * Creates a fully initialized Article object with all properties set.
     * Typically used when retrieving articles from the database.
     * </p>
     *
     * @param id        the unique article identifier
     * @param title     the article title
     * @param snippet   a brief excerpt of the article
     * @param timestamp the creation or retrieval timestamp
     * @param category  the article category
     * @param comments  user comments or notes
     * @param rating    user rating
     */
    public Article(int id, String title, String snippet, String timestamp, String category, String comments,
            int rating) {
        this.id = id;
        this.title = title;
        this.snippet = snippet;
        this.timestamp = timestamp;
        this.category = category;
        this.comments = comments;
        this.rating = rating;
    }

    /**
     * Gets the article ID.
     * 
     * @return the article ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the article title.
     * 
     * @return the article title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the article snippet.
     * 
     * @return a brief excerpt of the article
     */
    public String getSnippet() {
        return snippet;
    }

    /**
     * Gets the article timestamp.
     * 
     * @return the creation or retrieval timestamp
     */
    public String getTimestamp() {
        return timestamp;
    }

    /**
     * Gets the article category.
     * 
     * @return the category name
     */
    public String getCategory() {
        return category;
    }

    /**
     * Gets user comments or notes.
     * 
     * @return the user comments
     */
    public String getComments() {
        return comments;
    }

    /**
     * Gets the article rating.
     * 
     * @return the user rating
     */
    public int getRating() {
        return rating;
    }

    /**
     * Sets the article category.
     * 
     * @param category the new category name
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Sets user comments or notes.
     * 
     * @param comments the new comments
     */
    public void setComments(String comments) {
        this.comments = comments;
    }

    /**
     * Sets the article rating.
     * 
     * @param rating the new rating value
     */
    public void setRating(int rating) {
        this.rating = rating;
    }

    /**
     * Returns the article title as a string representation.
     * 
     * @return the article title
     */
    @Override
    public String toString() {
        return title;
    }
}

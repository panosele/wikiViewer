package service;

/**
 * Service for searching and retrieving Wikipedia articles.
 * <p>
 * This service handles communication with the Wikipedia API to search for articles
 * based on keywords and parse the JSON responses into Article objects.
 * Uses OkHttp for HTTP requests and Gson for JSON parsing.
 * </p>
 *
 * @author panos
 * @version 1.0
 * @see Article
 * @see OkHttpClient
 */
import com.google.gson.*;
import okhttp3.*;
import org.jsoup.Jsoup;
import model.Article;

import java.util.ArrayList;
import java.util.List;

public class WikiService {
    /** The base URL for the Greek Wikipedia API. */
    private static final String BASE_URL = "https://el.wikipedia.org/w/api.php?action=query&list=search&format=json&srsearch=";
    /** HTTP client for making requests to Wikipedia API. */
    private final OkHttpClient client = new OkHttpClient();

    /**
     * Searches Wikipedia for articles matching the given keyword.
     * <p>
     * Sends a request to the Wikipedia API and parses the JSON response
     * to create Article objects. The search is performed on the Greek Wikipedia.
     * </p>
     *
     * @param keyword the search keyword
     * @return a {@link List} of {@link Article} objects matching the search
     * @throws Exception if an HTTP error or JSON parsing error occurs
     */
    public List<Article> searchArticles(String keyword) throws Exception {
        String url = BASE_URL + keyword;
        Request req = new Request.Builder()
                .url(url)
                .header("User-Agent", "WikiViewer/1.0 (University Project)")
                .build();

        Response resp = client.newCall(req).execute();
        String json = resp.body().string();
        return parseArticles(json);
    }

    /**
     * Parses the JSON response from Wikipedia API into Article objects.
     * <p>
     * Extracts article information from the JSON response including title,
     * snippet, and timestamp. HTML tags are stripped from the snippet.
     * </p>
     *
     * @param json the JSON response string from Wikipedia API
     * @return a {@link List} of parsed {@link Article} objects
     */
    private List<Article> parseArticles(String json) {
        List<Article> articles = new ArrayList<>();
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonArray arr = root.getAsJsonObject("query").getAsJsonArray("search");
        for (JsonElement e : arr) {
            JsonObject obj = e.getAsJsonObject();
            String title = obj.get("title").getAsString();
            String snippet = Jsoup.parse(obj.get("snippet").getAsString()).text();
            String timestamp = obj.get("timestamp").getAsString();
            articles.add(new Article(title, snippet, timestamp));
        }
        return articles;
    }
}

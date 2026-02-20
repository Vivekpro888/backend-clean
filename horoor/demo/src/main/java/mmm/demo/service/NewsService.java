package mmm.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class NewsService {

    @Value("${apitube.api.key}")
    private String apiKey;

    private static final String API_URL =
            "https://api.apitube.io/v1/news/everything" +
                    "?topic.id=industry.crypto_news" +
                    "&language.code=en" +
                    "&api_key=";

    private final ObjectMapper mapper = new ObjectMapper();

    public List<JsonNode> getCleanCryptoNews() throws Exception {

        RestTemplate restTemplate = new RestTemplate();
        String finalUrl = API_URL + apiKey;

        String response = restTemplate.getForObject(finalUrl, String.class);

        System.out.println("RAW RESPONSE:");
        System.out.println(response.substring(0, Math.min(500, response.length())));

        JsonNode root = mapper.readTree(response);

        // 🔥 FIND RESULTS ARRAY DYNAMICALLY
        JsonNode resultsNode = findResultsArray(root);

        List<JsonNode> safeNews = new ArrayList<>();

        if (resultsNode != null && resultsNode.isArray()) {
            for (JsonNode item : resultsNode) {

                // ✅ Correct article URL
                String articleUrl =
                        item.path("story").path("uri").asText("");

                if (isValidUrl(articleUrl)) {
                    safeNews.add(item);
                }
            }
        }

        System.out.println("FINAL NEWS COUNT = " + safeNews.size());
        return safeNews;
    }

    /**
     * 🔍 Finds the first array named results / articles anywhere in JSON
     */
    private JsonNode findResultsArray(JsonNode node) {

        if (node.isArray()) return node;

        if (node.isObject()) {
            Iterator<String> fields = node.fieldNames();
            while (fields.hasNext()) {
                String field = fields.next();
                JsonNode child = node.get(field);

                if ((field.equalsIgnoreCase("results")
                        || field.equalsIgnoreCase("articles"))
                        && child.isArray()) {
                    return child;
                }

                JsonNode deepSearch = findResultsArray(child);
                if (deepSearch != null) return deepSearch;
            }
        }
        return null;
    }

    private boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return uri.getScheme() != null &&
                    (uri.getScheme().equals("http") ||
                            uri.getScheme().equals("https"));
        } catch (Exception e) {
            return false;
        }
    }
}

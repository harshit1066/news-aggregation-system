package harshit.anand.newsAggregationSystem.source;

import harshit.anand.newsAggregationSystem.model.NewsArticle;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BbcNewsClient implements NewsSourceClient {

    private final ObjectMapper mapper;

    @Override
    public List<NewsArticle> fetchNews() {

        try {

            InputStream is =
                    getClass().getResourceAsStream("/bbc.json");

            if (is == null) {
                throw new RuntimeException("bbc.json not found");
            }

            JsonNode root = mapper.readTree(is);

            List<NewsArticle> result = new ArrayList<>();

            for (JsonNode n : root) {

                result.add(
                        NewsArticle.builder()
                                .articleId(UUID.randomUUID().toString())
                                .title(n.path("title").asText(""))
                                .summary(n.path("summary").asText(""))
                                .sourceName("BBC")
                                .articleUrl(n.path("link").asText(""))
                                .category(n.path("topic").asText("General"))
                                .publishedAt(LocalDateTime.now())
                                .build()
                );
            }

            return result;

        } catch (Exception e) {

            System.err.println("Failed BBC ingestion: "
                    + e.getMessage());

            return Collections.emptyList();
        }
    }

    @Override
    public String getSourceName() {
        return "BBC";
    }
}
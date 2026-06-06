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
public class CnnNewsClient
        implements NewsSourceClient {

    private final ObjectMapper mapper;

    @Override
    public List<NewsArticle> fetchNews() {

        try {

            InputStream is =
                    getClass()
                            .getResourceAsStream(
                                    "/cnn.json");

            JsonNode node =
                    mapper.readTree(is);

            List<NewsArticle> result =
                    new ArrayList<>();

            for(JsonNode n : node){

                result.add(
                        NewsArticle.builder()
                                .articleId(
                                        UUID.randomUUID().toString())
                                .title(
                                        n.get("headline").asText())
                                .summary(
                                        n.get("description").asText())
                                .sourceName("CNN")
                                .articleUrl(
                                        n.get("url").asText())
                                .category(
                                        n.get("category").asText())
                                .publishedAt(
                                        LocalDateTime.now())
                                .build()
                );
            }

            return result;

        } catch(Exception e){

            return Collections.emptyList();
        }
    }

    @Override
    public String getSourceName() {
        return "CNN";
    }
}
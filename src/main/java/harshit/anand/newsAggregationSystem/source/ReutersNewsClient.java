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
public class ReutersNewsClient
        implements NewsSourceClient {

    private final ObjectMapper mapper;

    @Override
    public List<NewsArticle> fetchNews() {

        try {

            InputStream is =
                    getClass()
                            .getResourceAsStream(
                                    "/reuters.json");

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
                                        n.get("newsTitle").asText())
                                .summary(
                                        n.get("content").asText())
                                .sourceName("Reuters")
                                .articleUrl(
                                        n.get("articleLink").asText())
                                .category(
                                        n.get("category").asText())
                                .publishedAt(
                                        LocalDateTime.now())
                                .build()
                );
            }

            return result;

        } catch(Exception e){

            System.out.println(
                    "Failed Reuters ingestion: "
                            + e.getMessage());

            return Collections.emptyList();
        }
    }

    @Override
    public String getSourceName() {
        return "Reuters";
    }
}
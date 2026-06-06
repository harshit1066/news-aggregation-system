package harshit.anand.newsAggregationSystem.service;

import harshit.anand.newsAggregationSystem.model.NewsArticle;
import harshit.anand.newsAggregationSystem.repository.NewsRepository;
import harshit.anand.newsAggregationSystem.source.NewsSourceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsIngestionService {

    private final List<NewsSourceClient> clients;

    private final NewsRepository repository;

    public void ingestNews() {

        for (NewsSourceClient client : clients) {

            try {

                List<NewsArticle> news =
                        client.fetchNews();

                for (NewsArticle article : news) {

                    if (article.getTitle() == null) {
                        continue;
                    }

                    repository.save(article);
                }

            } catch (Exception e) {

                System.out.println(
                        "Failed source : "
                                + client.getSourceName()
                );
            }
        }
    }
}
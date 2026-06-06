package harshit.anand.newsAggregationSystem.service;

import harshit.anand.newsAggregationSystem.model.NewsArticle;
import harshit.anand.newsAggregationSystem.repository.NewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsQueryService {

    private final NewsRepository repository;

    public List<NewsArticle> getNews(
            String source,
            String category,
            String sort) {


        // Source only
        if (source != null) {
            return repository.findBySourceName(source);
        }

        // Category only
        if (category != null) {
            return repository.findByCategory(category);
        }

        // Sort by recency
        if ("recent".equalsIgnoreCase(sort)) {
            return repository.findAllByOrderByPublishedAtDesc();
        }

        // Default
        return repository.findAll();
    }
}
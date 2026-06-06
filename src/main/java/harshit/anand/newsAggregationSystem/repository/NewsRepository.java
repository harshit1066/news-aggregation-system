package harshit.anand.newsAggregationSystem.repository;

import harshit.anand.newsAggregationSystem.model.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import harshit.anand.newsAggregationSystem.model.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsRepository
        extends JpaRepository<NewsArticle, String> {

    // Filter by source
    List<NewsArticle> findBySourceName(String sourceName);

    // Filter by category
    List<NewsArticle> findByCategory(String category);

    // Sort by recency
    List<NewsArticle> findAllByOrderByPublishedAtDesc();

}
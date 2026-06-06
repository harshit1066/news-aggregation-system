package harshit.anand.newsAggregationSystem.source;

import harshit.anand.newsAggregationSystem.model.NewsArticle;

import java.util.List;

public interface NewsSourceClient {

    List<NewsArticle> fetchNews();

    String getSourceName();
}
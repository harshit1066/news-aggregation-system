package harshit.anand.newsAggregationSystem.controller;

import harshit.anand.newsAggregationSystem.model.NewsArticle;
import harshit.anand.newsAggregationSystem.service.NewsQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final
    NewsQueryService service;

    @GetMapping
    public List<NewsArticle> getNews(

            @RequestParam(
                    required = false)
            String source,

            @RequestParam(
                    required = false)
            String category,
            @RequestParam(
                    required = false)
            String sort) {

        return service.getNews(
                source,
                category,sort);
    }

}
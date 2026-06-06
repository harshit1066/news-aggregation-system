package harshit.anand.newsAggregationSystem.runner;

import harshit.anand.newsAggregationSystem.service.NewsIngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupRunner implements CommandLineRunner {

    private final NewsIngestionService newsIngestionService;

    @Override
    public void run(String... args) {

        System.out.println("Starting news ingestion...");

        newsIngestionService.ingestNews();
    }
}
package harshit.anand.newsAggregationSystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsArticle {

    @Id
    private String articleId;

    private String title;

    @Column(length = 2000)
    private String summary;

    private String sourceName;

    private LocalDateTime publishedAt;

    private String articleUrl;

    private String category;

}
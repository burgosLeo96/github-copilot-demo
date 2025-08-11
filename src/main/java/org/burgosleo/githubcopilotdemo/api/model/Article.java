package org.burgosleo.githubcopilotdemo.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "articles")
public class Article {
    @Id
    private String id;
    private String title;
    private String content;
    private String authorId;
    private Instant publishedDate;
    private Instant lastUpdatedDate;
    private List<String> tags;
    private List<Comment> comments;
    private Status status;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Comment {
        private String commenterName;
        private String commentText;
        private Instant commentDate;
    }

    public enum Status {
        DRAFT, PUBLISHED, ARCHIVED
    }
}


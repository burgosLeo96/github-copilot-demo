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
@Document(collection = "authors")
public class Author {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String bio;
    private Instant dateOfBirth;
    private List<SocialMediaLink> socialMediaLinks;
    private List<String> expertiseAreas;
    private Instant joinedDate;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SocialMediaLink {
        private String platform;
        private String url;
    }
}


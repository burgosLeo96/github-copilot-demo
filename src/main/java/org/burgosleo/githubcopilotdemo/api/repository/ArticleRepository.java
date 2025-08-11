package org.burgosleo.githubcopilotdemo.api.repository;

import org.burgosleo.githubcopilotdemo.api.model.Article;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends MongoRepository<Article, String> {
    // Additional query methods can be defined here if needed
}


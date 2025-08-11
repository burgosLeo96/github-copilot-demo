package org.burgosleo.githubcopilotdemo.api.repository;

import org.burgosleo.githubcopilotdemo.api.model.Author;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends MongoRepository<Author, String> {
    // Additional query methods can be defined here if needed
}


package org.burgosleo.githubcopilotdemo.api.services;

import lombok.RequiredArgsConstructor;
import org.burgosleo.githubcopilotdemo.api.model.Author;
import org.burgosleo.githubcopilotdemo.api.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    public List<Author> retrieve() {
        return authorRepository.findAll();
    }

    public Optional<Author> retrieveById(String id) {
        return authorRepository.findById(id);
    }

    public Author create(Author author) {
        return authorRepository.save(author);
    }

    public Optional<Author> update(String id, Author updatedAuthor) {
        return authorRepository.findById(id)
                .map(existing -> {
                    updatedAuthor.setId(id);
                    return authorRepository.save(updatedAuthor);
                });
    }

    public void delete(String id) {
        authorRepository.deleteById(id);
    }
}

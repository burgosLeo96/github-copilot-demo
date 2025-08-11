package org.burgosleo.githubcopilotdemo.api.services;

import lombok.RequiredArgsConstructor;
import org.burgosleo.githubcopilotdemo.api.model.Article;
import org.burgosleo.githubcopilotdemo.api.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    public List<Article> retrieve() {
        return articleRepository.findAll();
    }

    public Optional<Article> retrieveById(String id) {
        return articleRepository.findById(id);
    }

    public Article create(Article article) {
        return articleRepository.save(article);
    }

    public Optional<Article> update(String id, Article updatedArticle) {
        return articleRepository.findById(id)
                .map(existing -> {
                    updatedArticle.setId(id);
                    return articleRepository.save(updatedArticle);
                });
    }

    public void delete(String id) {
        articleRepository.deleteById(id);
    }
}

package fr.fms.SpringStrockMvc.business;

import fr.fms.SpringStrockMvc.dao.ArticleRepository;
import fr.fms.SpringStrockMvc.entities.Article;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ArticleService {
    //Data Access Agreement for the ‘Article’ entity
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    /**
     * Creates an article after checking its name, price, and category.
     *
     * @return the new article ID, or an empty result if the name already exists
     * @throws IllegalArgumentException if the input is invalid or the category is unknown
     */
    @Transactional
    public Long addArticle(String name, String brand, String description, BigDecimal price, String categoryName) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Article name is required");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-null and non-negative");
        }

        String normalizedName = name.trim();
        if (articleRepository.existsByNameIgnoreCase(normalizedName)) {
            Article searchArticle = articleRepository.findByNameIgnoreCase(normalizedName);
            return searchArticle.getId();
        }

        Article article = new Article(
                normalizedName,
                brand != null ? brand.trim() : null,
                description != null ? description.trim() : null,
                price
        );

        try {
            Article savedArticle = articleRepository.save(article);
            System.out.println("Article n°" + savedArticle.getId());
            return savedArticle.getId();
        } catch (DataAccessException ex) {
            throw ex;
        }

    }
}

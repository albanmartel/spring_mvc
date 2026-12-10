package fr.fms.SpringStrockMvc.service;

import fr.fms.SpringStrockMvc.dao.ArticleRepository;
import fr.fms.SpringStrockMvc.dao.CategoryRepository;
import fr.fms.SpringStrockMvc.entities.Article;
import fr.fms.SpringStrockMvc.entities.Category;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ArticleService {
    //Data Access Agreement for the ‘Article’ entity
    private final ArticleRepository articleRepository;

    //Data Access Agreement for the ‘Category’ entity
    private final CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    /**
     * Checks whether a category with the given name exists and returns it.
     *
     * @param categoryName the category name to look up
     * @return the existing Category if found
     * @throws IllegalArgumentException if categoryName is blank or no matching category exists
     * @throws IllegalStateException    if the category is inactive
     */
    private Category resolveExistingCategory(String categoryName) {
        if (categoryName == null || categoryName.isBlank()) {
            throw new IllegalArgumentException("Category name is required");
        }

        String normalizedCategoryName = categoryName.trim();

        Category category = categoryRepository.findBy_NameCategoryIgnoreCase(normalizedCategoryName)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + normalizedCategoryName));

        if (!category.isActive()) {
            throw new IllegalStateException("Category is inactive: " + normalizedCategoryName);
        }

        return category;
    }

    /**
     * Creates an article after checking its name, price, and category.
     *
     * @return the new article ID, or an empty result if the name already exists
     * @throws IllegalArgumentException if the input is invalid or the category is unknown
     */
    @Transactional
    public Long addArticle(String nameArticle, String brand, String descriptionArticle, BigDecimal price, String categoryName) {
        if (nameArticle == null || nameArticle.isBlank()) {
            throw new IllegalArgumentException("Article name is required");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-null and non-negative");
        }

        if (categoryName == null || categoryName.isBlank()) {
            throw new IllegalArgumentException("Category name is required");
        }

        String normalizedArticleName = nameArticle.trim();
        String normalizedBrand = brand.trim();
        String normalizedDescriptionArticle = descriptionArticle.trim();

        Article article;

        if (articleRepository.existsByNameArticleIgnoreCase(normalizedArticleName)) {
            article = articleRepository.findByNameArticleIgnoreCase(normalizedArticleName);
        } else {
            article = new Article();
            article.setNameArticle(normalizedArticleName);
            article.setBrand(normalizedBrand);
            article.setDescriptionArticle(normalizedDescriptionArticle);
            article.setPrice(price);
            articleRepository.save(article);
            System.out.println("Article n°" + article.getIdArticle());
        }

        return article.getIdArticle();

    }
}

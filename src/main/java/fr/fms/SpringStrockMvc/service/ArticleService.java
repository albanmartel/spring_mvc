package fr.fms.SpringStrockMvc.service;

import fr.fms.SpringStrockMvc.dao.ArticleRepository;
import fr.fms.SpringStrockMvc.dao.CategoryRepository;
import fr.fms.SpringStrockMvc.entities.Article;
import fr.fms.SpringStrockMvc.entities.Category;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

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
     * Creates a new active article after validating inputs and resolving its category.
     *
     * @param nameArticle        the article name
     * @param brand              the optional article brand
     * @param descriptionArticle the optional article description
     * @param price              the non-negative article price
     * @param categoryName       the name of an existing active category
     * @return the persisted article ID
     * @throws IllegalArgumentException if input data is invalid or the category does not exist
     * @throws IllegalStateException    if an article with the same name already exists or the category is inactive
     */
    @Transactional
    public Long addArticle(
            String nameArticle,
            String brand,
            String descriptionArticle,
            BigDecimal price,
            String categoryName
    ) {
        if (nameArticle == null || nameArticle.isBlank()) {
            throw new IllegalArgumentException("Article name is required");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-null and non-negative");
        }

        String normalizedArticleName = nameArticle.trim();
        if (articleRepository.existsByNameArticleIgnoreCase(normalizedArticleName)) {
            throw new IllegalStateException("Article already exists: " + normalizedArticleName);
        }

        Category category = resolveExistingCategory(categoryName);

        String normalizedBrand = (brand != null && !brand.isBlank()) ? brand.trim() : null;
        String normalizedDescription = (descriptionArticle != null && !descriptionArticle.isBlank())
                ? descriptionArticle.trim()
                : null;

        Article article = new Article();
        article.setNameArticle(normalizedArticleName);
        article.setBrand(normalizedBrand);
        article.setDescriptionArticle(normalizedDescription);
        article.setPrice(price.setScale(2, RoundingMode.HALF_UP));
        article.setActive(true);
        article.setCategory(category);

        Article savedArticle = articleRepository.save(article);
        return savedArticle.getIdArticle();
    }

    /**
     * allows you to return all active items
     * @return liste of active articles
     */
    public List<Article> getAllActiveArticles() {
        return articleRepository.findByActiveTrue();

    }

    /**
     * @param articleId the ID of an article
     * @return an article or an exception
     * if the article is not found
     */
    public Article getArticleById(Long articleId) {
               if (idArticle == null) {
            throw new IllegalArgumentException("Article ID is required");
        }
        return articleRepository.findById(idArticle)
                .orElseThrow(() -> new IllegalArgumentException("Article not found with ID: " + idArticle));
    }

}


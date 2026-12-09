package fr.fms.SpringStrockMvc.business;

import fr.fms.SpringStrockMvc.dao.ArticleRepository;
import fr.fms.SpringStrockMvc.dao.CategoryRepository;
import org.springframework.transaction.annotation.Transactional;

public class CategoryService {
    private final CategoryRepository categoryRepository;

    private final ArticleRepository articleRepository;

    public CategoryService(CategoryRepository categoryRepository, ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
    }

    @Transactional
    public void deactivateCategory(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Category id must not be null");
        }

        int updatedRows = categoryRepository.deactivateById(id);

        if (updatedRows == 0) {
            throw new IllegalArgumentException("Category not found with id: " + id);
        }

        /**
         * also deactivate the Articles linked to this category
         */
        articleRepository.deactivateByCategoryId(id);
    }
}

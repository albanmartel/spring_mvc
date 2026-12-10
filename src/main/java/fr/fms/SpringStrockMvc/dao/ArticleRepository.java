package fr.fms.SpringStrockMvc.dao;


import fr.fms.SpringStrockMvc.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    // find all Articles
    List<Article> findAll();
    // find all active articles
    List<Article> findByActiveTrue();

    // find all unactive articles
    List<Article> findByActiveFalse();

    // find all Articles order by name and alphabetical order
    List<Article> findAllByOrderByNameArticleAsc();

    // find all Articles order by name and reverse alphabetical order
    List<Article> findAllByOrderByNameArticleDesc();

    // find all Articles corresponding to a specific brand
    List<Article> findByBrand(String brand);

    // find all Articles corresponding to a brand like something
    List<Article> findByBrandContains(String brandLike);

    // find all Articles corresponding to a brand and a price
    List<Article> findByBrandAndPrice(String brandLike, double price);

    // find all Articles corresponding to a brand and a price greater than
    List<Article> findByBrandAndPriceGreaterThan(String brandLike, double price);

    // find an article by its name
    Article findByNameArticle(String name);

    // find an article by its name containing a motive ignoring case
    Article findByNameArticleIgnoreCase(String name);

    // find all articles containing a specific description and brand
    List<Article> findAllByBrandAndDescriptionArticleContains(String brand, String descriptionLike);

    // find all articles corresponding to Category Id
    List<Article> findByCategory_IdCategory(Long categoryId);

    // find all articles corresponding to Category Name
    List<Article> findByCategory_NameCategory(String name);

    // find all articles corresponding to Category Name ignoring Case
    List<Article> findByCategory_NameCategoryIgnoreCase(String name);

    // return if article with this name exists
    boolean existsByNameArticle(String name);

    // return if article with this name exists, the case is ignoring in the name
    boolean existsByNameArticleIgnoreCase(String name);

    // test if Article corresponding to Id exists
    boolean existsByIdArticle(Integer id);

    // traditional method for deleting an article
    void deleteByIdArticle(Integer integer);

    // safer method for deleting an article
    @Transactional
    default boolean deleteByIdSafe(Integer id){
        if (!existsByIdArticle(id)) {
            return false;
        }
        deleteByIdArticle(id);
        return true;
    }


    /**
     * Deactivates all articles belonging to the given category.
     *
     * @param id the identifier of the category
     * @return the number of updated rows
     * (1 if deactivated, 0 if not found)
     */
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Article a SET a.active = false WHERE a.category.idCategory = :id")
    int deactivateByCategoryId(@Param("id") Long id);
}
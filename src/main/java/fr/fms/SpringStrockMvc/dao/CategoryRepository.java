package fr.fms.SpringStrockMvc.dao;


import fr.fms.SpringStrockMvc.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Searches for a category whose name exactly matches the provided value.
    Category findByName(String Name);

    // Searches for a category whose name contains the specified value.
    Category findByNameContains(String Name);

    // Searches for a category by its ID.
    // “Optional” accounts for the case where no category matches.
    //Category findById(Integer id);
    //Optional<Category> findById(long id);

    // Find all By Name alphabetical order
    List<Category> findAllByOrderBy_NameCategoryAsc();

    // Find all By Name reverse alphabetical order
    List<Category> findAllByOrderBy_NameCategoryDesc();

    // Find all the active categories
    List<Category> findByActiveTrue();

    // return if a corresponding name category exists, case is ignore
    boolean existsBy_NameCategoryIgnoreCase(String name);

    // return if a corresponding id category exists
    boolean existsBy_IdCategory(Long id);

    // return the category corresponding to a name, case is ignore in the name
    Optional<Category> findBy_NameCategoryIgnoreCase(String name);

    /**
     * Deactivates a category by setting its active status to false.
     *
     * @param id the identifier of the category to deactivate
     * @return the number of updated rows (1 if deactivated, 0 if not found)
     */
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Category c SET c.active = false WHERE c.idCategory = :id")
    int deactivateById(@Param("id") Long id);


}

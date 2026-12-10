package fr.fms.SpringStrockMvc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
/**
 * @Data includes
 * @Getter, @Setter, @ToString, @EqualsAndHashCode and @RequiredArgsConstructor.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Article {

    /**
     * Primary key generated automatically by the database using identity columns.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idArticle;

    /**
     * Name of the article.
     */
    private String nameArticle;

    /**
     * Brand of the article.
     */
    private String brand;

    /**
     * category foreign key column in the Article table
     *
     * @ManyToOne:
     * indicates that multiple Article entities (Many)
     * can reference a single Category entity (One).
     * This is the relationship defined on the
     * side of the table containing the foreign key.
     *
     */
    @ManyToOne
    @JoinColumn(name = "idCategory", nullable = false)
    private Category category;

    /**
     * Description of the article
     * Specific annotation to ask hibernate to have a TEXT SQL type in the column
     */
    @Column(columnDefinition = "TEXT")
    private String descriptionArticle;

    /**
     * Price of Article
     *
     * precision = 10 (total precision):
     * the maximum total number of digits
     * that the number can contain (whole number and decimal part combined).
     *
     * scale = 2 (scale / decimal places):
     * the maximum number of digits after the decimal point.
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal price = null;

    /**
     * State of Article active or unactive
     *
     * By default, the status is active.
     * However, if a category is deleted,
     * it will be set to inactive.
     */
    @Column(nullable = false)
    private boolean active = true;

    public Article(String nameArticle, String brand, String descriptionArticle, BigDecimal price, Category category) {
        this.nameArticle = nameArticle;
        this.brand = brand;
        this.descriptionArticle = descriptionArticle;
        this.price = price;
        this.category = category;
    }
}

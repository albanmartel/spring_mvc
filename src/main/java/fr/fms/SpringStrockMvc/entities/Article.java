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
    private Long id;

    /**
     * Name of the article.
     */
    private String name;

    /**
     * Brand of the article.
     */
    private String brand;

    /**
     * Description of the article
     * Specific annotation to ask hibernate to have a TEXT SQL type in the column
     */
    @Column(columnDefinition = "TEXT")
    private String description;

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
    private BigDecimal price;

    public Article(String name, String brand, String description, BigDecimal price) {
        this.name = name;
        this.brand = brand;
        this.description = description;
        this.price = price;
    }

}

package fr.fms.SpringStrockMvc.entities;

import jakarta.persistence.*;
import lombok.*;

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
     */
    private Double price;

    public Article(String name, String brand, String description, Double price) {
        this.name = name;
        this.brand = brand;
        this.description = description;
        this.price = price;
    }
}

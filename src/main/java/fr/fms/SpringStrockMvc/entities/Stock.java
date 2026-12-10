package fr.fms.SpringStrockMvc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
/**
 * @Data includes
 * @Getter, @Setter, @ToString, @EqualsAndHashCode and @RequiredArgsConstructor.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idStock;

    /**
     * quantity currently available in stock
     * (must be greater than or equal to zero).
     */
    private Integer quantity;

    private Long stockId;

    /**
     * reorder alert threshold (e.g. 5).
     * When the quantity falls below this threshold,
     * an administrator knows that an order needs to be placed with a supplier.
     */
    private Integer reorderThreshold;

    /**
     * a setting that allows you to record
     * the date and time of the last stock update
     */
    @Column(nullable = false)
    private LocalDateTime lastUpdated;

    @OneToOne
    @JoinColumn(name = "article_id", nullable = false, unique = true)
    private Article article;

    public Stock(Integer quantity, Long stockId) {
        this.quantity = quantity;
        this.stockId = stockId;
    }
}

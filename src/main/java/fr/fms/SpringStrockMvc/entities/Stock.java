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
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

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

    public Stock(Integer quantity, Long stockId) {
        this.quantity = quantity;
        this.stockId = stockId;
    }
}

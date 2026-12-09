package fr.fms.SpringStrockMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
/**
 * @Data includes
 * @Getter, @Setter, @ToString, @EqualsAndHashCode and @RequiredArgsConstructor.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAccount {
    /**
     * user account id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * user account username
     */
    private String userName;

    /**
     * user account password
     */
    private String password;

    /**
     * user account state
     */
    private boolean active;
}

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

    /**
     * defines the user’s status based on
     * a role enumeration: user or administrator.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}

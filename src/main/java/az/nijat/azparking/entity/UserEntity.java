package az.nijat.azparking.entity;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "users",
        check = {
                @CheckConstraint(
                        name = "chk_users_1",
                        constraint = "role in ('ROLE_ADMIN', 'ROLE_EMPLOYEE', 'ROLE_CUSTOMER')"
                )
        }
)
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false,
            unique = true
    )
    private String pin;
    private String password;

    @ManyToOne
    @JoinColumn(name = "user_details_id")
    private UserDetailsEntity userDetails;

    @Column(nullable = false)
    private Double balance;

    @ManyToOne
    private UserTypeEntity userType;

    @Column(nullable = false)
    private Boolean existsAppAccount;

    private LocalDateTime createDate;
    private Boolean status;
    private LocalDateTime updateDate;
}

package az.nijat.azparking.entity;

import az.nijat.azparking.enums.Role;
import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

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
    private String phoneNumber;
    private String password;

    @Column(nullable = false)
    private Double balance;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false)
    private Boolean existsAppAccount;

    @ManyToOne
    @JoinColumn(name = "citizen_id")
    private CitizenEntity citizen;
}

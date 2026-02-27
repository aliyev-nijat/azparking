package az.nijat.azparking.entity;

import az.nijat.azparking.enums.Gender;
import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "citizens",
        check = {
        @CheckConstraint(
                name = "chk_citizens_2",
                constraint = "char_length(pin) = 7"
        )
})
public class CitizenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String surname;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(
            nullable = false,
            unique = true
    )
    private String pin;
    private LocalDateTime birthDate;
}

package az.nijat.azparking.entity;

import az.nijat.azparking.entity.enums.Gender;
import az.nijat.azparking.entity.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {

    @Id
    private Long id;
    private String name;
    private String surname;
    private LocalDate birth;
    private String PIN;

    @Enumerated(EnumType.STRING)
    private Gender gender;
    private String phoneNumber;
    private Double balance;

    @Enumerated(EnumType.STRING)
    private Role role;
    private Boolean existsAppAccount;
}

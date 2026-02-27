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

@Entity
@Table(
        name = "cars",
        check = {
                @CheckConstraint(
                        name = "chk_cars_1",
                        constraint = "char_length(plate_number) = 7"
                ),
                @CheckConstraint(
                        name = "chk_cars_2",
                        constraint = "char_length(serial_number) = 7"
                )

        }
)
public class CarEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String plateNumber;
    private String color;
    private String model;

    @Column(nullable = false, unique = true)
    private String serialNumber;

    @ManyToOne
    @JoinColumn(
            name = "owner",
            nullable = false
    )
    private UserEntity owner;
}

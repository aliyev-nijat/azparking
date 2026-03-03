package az.nijat.azparking.entity;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "illegal_parks",
        check = {
                @CheckConstraint(
                        name = "chk_illegal_parks_1",
                        constraint = "char_length(plate_number) = 7"
                )
        }
)
public class IllegalParkEntity {

    @Id
    private Long id;

    @Column(nullable = false)
    private String plateNumber;

    @ManyToOne
    @JoinColumn(
            name = "point_id",
            nullable = false)
    private PointEntity point;

    @ManyToOne
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private UserEntity detectedBy;

    @Column(nullable = false)
    private LocalDateTime detectedDate;
    private LocalDateTime createDate;
}

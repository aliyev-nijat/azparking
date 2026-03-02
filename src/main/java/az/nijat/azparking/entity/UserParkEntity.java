package az.nijat.azparking.entity;

import az.nijat.azparking.enums.UserParkStatus;
import az.nijat.azparking.enums.StartedWith;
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

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_parks"
)
public class UserParkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserParkStatus status;

    @JoinColumn(nullable = false)
    private Boolean paid;

    @ManyToOne
    @JoinColumn(
            name = "point_id",
            nullable = false
    )
    private PointEntity point;

    @ManyToOne
    @JoinColumn(
            name = "car_id",
            nullable = false
    )
    private CarEntity car;

    @ManyToOne
    @JoinColumn(
            name = "customer",
            nullable = false
    )
    private UserEntity customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StartedWith startedWith;

    @ManyToOne
    @JoinColumn(name = "payment_type_id")
    private PaymentEntity payment;

    @Column(nullable = false)
    private LocalDateTime started;
    private LocalDateTime finished;
}

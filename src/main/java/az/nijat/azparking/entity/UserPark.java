package az.nijat.azparking.entity;

import az.nijat.azparking.entity.enums.UserParkStatus;
import az.nijat.azparking.entity.points.Point;
import az.nijat.azparking.entity.enums.StartedBy;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

import java.time.LocalDateTime;

@Entity
public class UserPark {

    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    private UserParkStatus status;
    private Boolean paid;

    @ManyToOne
    private Point point;

    @ManyToOne
    private Car car;

    @ManyToOne
    private User customer;

    @Enumerated(EnumType.ORDINAL)
    private StartedBy startedBy;

    @ManyToOne
    private Payment payment;
    private LocalDateTime started;
    private LocalDateTime finished;
}

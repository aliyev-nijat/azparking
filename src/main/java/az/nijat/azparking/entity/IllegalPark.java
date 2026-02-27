package az.nijat.azparking.entity;

import az.nijat.azparking.entity.points.Point;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class IllegalPark {

    @Id
    private Long id;

    @ManyToOne
    private User detectedBy;
    private LocalDateTime created;
    private String plateNumber;

    @ManyToOne
    private Point point;
}

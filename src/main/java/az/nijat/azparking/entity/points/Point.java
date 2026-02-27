package az.nijat.azparking.entity.points;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Point {

    @Id
    private Long id;
    private String address;
    private Double latitude;
    private Double longitude;

    @ManyToOne
    private Zone zone;
    private Double hourlyFee;
}

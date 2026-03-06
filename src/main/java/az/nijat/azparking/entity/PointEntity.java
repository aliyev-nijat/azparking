package az.nijat.azparking.entity;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "points",
        check = {
                @CheckConstraint(
                        name = "chk_point_1",
                        constraint = "hourly_fee >= 0"
                )
        }
)
public class PointEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double hourlyFee;
    private Double latitude;
    private Double longitude;
    private String address;

    @ManyToOne
    @JoinColumn(
            name = "zone_id",
            nullable = false
    )
    private ZoneEntity zone;
    private LocalDateTime createDate;
    private Boolean status;
    private LocalDateTime updateDate;
}

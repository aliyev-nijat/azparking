package az.nijat.azparking.entity.points;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Zone {

    @Id
    private Long id;
    private String title;
}

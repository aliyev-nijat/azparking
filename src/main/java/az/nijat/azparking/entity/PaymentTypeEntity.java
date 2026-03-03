package az.nijat.azparking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_type")
public class PaymentTypeEntity {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;
    private LocalDateTime createDate;
    private Boolean status;
    private LocalDateTime updateDate;
}

package az.nijat.azparking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Payment {

    @Id
    private Long id;
    private String type; // balance sms bankcard
}

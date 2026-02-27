package az.nijat.azparking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Car {

    @Id
    private Long id;
    private String plateNumber;
    private String color;
    private String model;
    private String serialNumber;
    private String type;

    @ManyToOne
    private User owner;
}

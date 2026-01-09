package fooddeliveryapp.foodcatalogue.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;

    private String description;

    @Column(name = "veg", nullable = false)
    private boolean veg;

    private double price;

    private int restaurantId;

    @Column(nullable = false , columnDefinition = "int default 0")
    private int quantity;
}

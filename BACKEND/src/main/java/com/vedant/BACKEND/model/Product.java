package com.vedant.BACKEND.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity  //Marks this class as a JPA entity, meaning Hibernate will map it to a database table
@Data //Initialise getter setters
@AllArgsConstructor //Creates a constructor that accepts all fields in the class as parameters, in the order they are declared.
@NoArgsConstructor //Creates a constructor with no parameters. Needed by JPA/Hibernate because it requires a default constructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //id is auto-generated
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    private Date releaseDate; //try not to change date format from here as when adding data from direct query, it might cause issues
    private boolean available;
    private int quantity;
    private String imageUrl;
}

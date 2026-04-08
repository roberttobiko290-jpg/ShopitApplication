package com.ShopIt.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ShopIt_Application", schema = "public")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long quantity;

}

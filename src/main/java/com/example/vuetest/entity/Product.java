package com.example.vuetest.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    private Long pcode;

    @Column(length = 500)
    private String productName;

    @Column(length = 500)
    private String productUrl;

    private String imageFile;

    private int minPrice;
    private int maxPrice;

    @Lob
    @Column(columnDefinition = "CLOB")
    private String priceTrendJson;

    @Lob
    @Column(columnDefinition = "CLOB")
    private String detailJson;
}

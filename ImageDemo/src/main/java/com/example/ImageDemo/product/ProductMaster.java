package com.example.ImageDemo.product;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class ProductMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    @Lob
//    @Column(columnDefinition = "BYTEA") // For Postgres
//    @Column(columnDefinition = "LONGBLOB") // For MySql
    private byte[] image;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
}
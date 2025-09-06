package com.example.service_offering.entity;

import jakarta.persistence.*;

@Entity
public class ServiceOffering {

    @Id
    @GeneratedValue ( strategy =  GenerationType.AUTO)
    private Long id;



    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private int price ;

    @Column(nullable = false)
    private int duration;

    @Column(nullable = false)
    private Long salonId ;

    @Column(nullable = false)
    private Long categoryId ;

    private String image;

    public ServiceOffering() {
        super();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    
    @Override
    public String toString() {
        return "ServiceOffering{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", duration=" + duration +
                ", salonId=" + salonId +
                ", categoryId=" + categoryId +
                ", image='" + image + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public ServiceOffering(Long id, String description, int price, int duration, Long salonId, Long categoryId, String image) {
        this.id = id;
        this.description = description;
        this.price = price;
        this.duration = duration;
        this.salonId = salonId;
        this.categoryId = categoryId;
        this.image = image;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Long getSalonId() {
        return salonId;
    }

    public void setSalonId(Long salonId) {
        this.salonId = salonId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }


    public void setName(String name) {
    }

    public String getName() {
        return "";
    }
}

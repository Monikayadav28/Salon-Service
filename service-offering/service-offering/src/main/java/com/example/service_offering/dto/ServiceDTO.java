package com.example.service_offering.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ServiceDTO {

    private Long id;


    //  Default Constructor (VERY IMPORTANT for JSON deserialization)
    public ServiceDTO() {
    }
    @Override
    public String toString() {
        return "ServiceDTO{" +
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

    public ServiceDTO(Long id, String description, int price, int duration, Long salonId, Long categoryId, String image) {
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

    private String description;

    public ServiceDTO(Long id, String description, int price, int duration, Long salonId, String name, Long categoryId, String image) {
        this.id = id;
        this.description = description;
        this.price = price;
        this.duration = duration;
        this.salonId = salonId;
        this.name = name;
        this.categoryId = categoryId;
        this.image = image;
    }

    private int price ;


    private int duration;


    private Long salonId ;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name ;
    private Long categoryId ;

    private String image;
}

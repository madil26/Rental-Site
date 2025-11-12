package com.madil.resort.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Embedded;
import java.util.Date;

@Entity
public class ResortModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String resort_id;
    private String resort_name;
    private String city;
    @Embedded
    private Availability availability;
    private int pricePerNight;
    private int maxCapacity;
    private String roomType;
    @Embedded
    private Reviews reviews;
    private String image;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }
    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public int getMaxCapacity() {
        return maxCapacity;
    }
    public void setMaxCapacity(int max_capacity) {
        this.maxCapacity = max_capacity;
    }
    public String getRoomType() {
        return roomType;
    }
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public String getResort_id() {
        return resort_id;
    }
    public void setResort_id(String resort_id) {
        this.resort_id = resort_id;
    }
    public String getResort_name() {
        return resort_name;
    }
    public void setResort_name(String resort_name) {
        this.resort_name = resort_name;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public Availability getAvailability() {
        return availability;
    }
    public void setAvailability(Availability availability) {
        this.availability = availability;
    }
    public Reviews getReviews() {
        return reviews;
    }
    public void setReviews(Reviews reviews) {
        this.reviews = reviews;
    }

    @Embeddable
    public static class Availability {
        private Date checkin_dt;
        private Date checkout_dt;

        public Date getCheckin_dt() {
            return checkin_dt;
        }
        public void setCheckin_dt(Date checkin_dt) {
            this.checkin_dt = checkin_dt;
        }
        public Date getCheckout_dt() {
            return checkout_dt;
        }
        public void setCheckout_dt(Date checkout_dt) {
            this.checkout_dt = checkout_dt;
        }
    }

    @Embeddable
    public static class Reviews {
        private double average_rating;
        private int num_reviews;

        public double getAverage_rating() {
            return average_rating;
        }
        public void setAverage_rating(double average_rating) {
            this.average_rating = average_rating;
        }
        public int getNum_reviews() {
            return num_reviews;
        }
        public void setNum_reviews(int num_reviews) {
            this.num_reviews = num_reviews;
        }
    }
}

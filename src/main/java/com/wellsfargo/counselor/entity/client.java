package com.wellsfargo.counselor.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class client {
    @Id
    @GeneratedValue()
    private long clientId;

    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String phoneNumber;
    
    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private Advisor advisors;

    @Column(nullable = false)
    private portfolio portfolio;

    protected client() {

    }

    public client(String name, String email, String phoneNumber, LocalDate dateOfBirth, Advisor advisors, portfolio portfolio) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
        this.advisors = advisors;
        this.portfolio = portfolio;
    }

    // Getters and setters
    public Long getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    public Advisor getAdvisors() {
        return advisors;
    }
    public void setAdvisors(Advisor advisors) {
        this.advisors = advisors;
    }
    public portfolio getPortfolio() {
        return portfolio;
    }
    public void setPortfolio(portfolio portfolio) {
        this.portfolio = portfolio;
    }
    @Override
    public String toString() {
        return "client [clientId=" + clientId + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber
                + ", dateOfBirth=" + dateOfBirth + ", advisors=" + advisors + ", portfolio=" + portfolio + "]";
    }
        
}

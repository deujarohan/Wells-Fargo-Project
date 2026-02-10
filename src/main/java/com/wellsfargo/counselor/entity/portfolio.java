package com.wellsfargo.counselor.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class portfolio {
    @Id
    @GeneratedValue()
    private long portfolioId;

    @Column(nullable = false)
    private client client;

    protected portfolio() {

    }

    public portfolio(client client) {
        this.client = client;
    }

    // Getters and setters
    public Long getPortfolioId() {
        return portfolioId;
    }

    public client getClient() {
        return client;
    }
    public void setClient(client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "portfolio [portfolioId=" + portfolioId + ", client=" + client + "]";
    }
}

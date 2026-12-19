package com.example.cookie.model;

import java.time.Instant;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class CookieHistory {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private Instant createdAt = Instant.now();

    protected CookieHistory() {}

    public CookieHistory(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Instant getCreatedAt() { return createdAt; }
}

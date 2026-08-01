package com.tcs.plts.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(nullable = false)
    private Instant expiryDate;

    public RefreshToken() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Instant getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Instant expiryDate) { this.expiryDate = expiryDate; }

    public static RefreshTokenBuilder builder() { return new RefreshTokenBuilder(); }

    public static class RefreshTokenBuilder {
        private RefreshToken token = new RefreshToken();
        public RefreshTokenBuilder id(Long id) { token.setId(id); return this; }
        public RefreshTokenBuilder user(User user) { token.setUser(user); return this; }
        public RefreshTokenBuilder token(String tokenStr) { token.setToken(tokenStr); return this; }
        public RefreshTokenBuilder expiryDate(Instant expiryDate) { token.setExpiryDate(expiryDate); return this; }
        public RefreshToken build() { return token; }
    }
}

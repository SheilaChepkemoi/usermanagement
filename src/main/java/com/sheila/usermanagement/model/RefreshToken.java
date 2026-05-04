package com.sheila.usermanagement.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class RefreshToken {
    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true)
    private String token;

    private Instant expiryDate;

    @ManyToOne
    private AppUsers appUser;
}

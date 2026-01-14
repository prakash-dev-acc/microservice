package com.tt.accounts.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends BaseEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String name;

    private String email;

    private String mobileNumber;
    @PrePersist
    public void prePersist()
    {
        this.setCreatedAt(LocalDateTime.now());
        this.setCreatedBy("Anonymous");
    }

    @PreUpdate
    public void preUpdate()
    {
        this.setUpdatedAt(LocalDateTime.now());
        this.setCreatedBy("Anonymous");
    }

}

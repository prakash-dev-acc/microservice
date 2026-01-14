package com.tt.accounts.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Table
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Accounts extends BaseEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_seq")
    @SequenceGenerator(
            name = "account_seq",
            sequenceName = "ACCOUNT_SEQ",
            initialValue = 1000000000,
            allocationSize = 1
    )
    private Long accountNumber;


    @OneToOne
    @JoinColumn(
            name = "customer_id",
            referencedColumnName = "customerId",
            updatable = false)
    private Customer customer;

    private String accountType;

    private String branchAddress;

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

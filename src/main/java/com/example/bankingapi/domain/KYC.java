package com.example.bankingapi.domain;

import jakarta.persistence.*;

//know your customer : is to verify that you are identified as customer
@Entity
public class KYC {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String nationalCardId;
    private Boolean isVerified;
    private Boolean isDeleted;

    @OneToOne
    @MapsId
    @JoinColumn(name = "cust_id")
    private Customer customer;

}

package com.supply365.common.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

public abstract class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String companyId;
    private String companyName;
    private String legalName;
    private String companyEmail;
    private String contactNumber;
    private String website;
    private String address;
    private String logoImageLink;
    private String taxIdentificationNumber;
    private String registrationNumber;
    private String country;
    private String currency;
    private String status;
    private String description;

}

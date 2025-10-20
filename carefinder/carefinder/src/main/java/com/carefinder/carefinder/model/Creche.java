package com.carefinder.carefinder.model;

import jakarta.persistence.*;

@Entity
@Table(name = "creches")
public class Creche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String city;
    private String province;
    private String category;
    private String address;
    private String contactNumber;
    @Column(length=2000)
    private String description;

    // getters/setters
    // (for brevity, generate via your IDE or Lombok)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getCity(){return city;}
    public void setCity(String city){this.city=city;}
    public String getProvince(){return province;}
    public void setProvince(String province){this.province=province;}
    public String getCategory(){return category;}
    public void setCategory(String category){this.category=category;}
    public String getAddress(){return address;}
    public void setAddress(String address){this.address=address;}
    public String getContactNumber(){return contactNumber;}
    public void setContactNumber(String contactNumber){this.contactNumber=contactNumber;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
}

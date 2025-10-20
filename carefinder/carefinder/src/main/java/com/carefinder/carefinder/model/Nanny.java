package com.carefinder.carefinder.model;

import jakarta.persistence.*;

@Entity
@Table(name = "nannies")
public class Nanny {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String city;
    private String province;
    private Integer experience;
    private String phone;
    @Column(length=2000)
    private String bio;

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getCity(){return city;}
    public void setCity(String city){this.city=city;}
    public String getProvince(){return province;}
    public void setProvince(String province){this.province=province;}
    public Integer getExperience(){return experience;}
    public void setExperience(Integer experience){this.experience=experience;}
    public String getPhone(){return phone;}
    public void setPhone(String phone){this.phone=phone;}
    public String getBio(){return bio;}
    public void setBio(String bio){this.bio=bio;}
}

package com.scm.entities;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contact {
  
    @Id
    private String id;
    private String name;
    private String email;
    private String address;
    private String phoneNumber;
    private String picture;
    private String description;

    private boolean favorite;
    private String websiteLink;
    private String LinkledInLink;

    private String cloudinaryImgPublicId;

    @ManyToOne
    private user user;

    @OneToMany(mappedBy = "contact" ,cascade = CascadeType.ALL, fetch=FetchType.LAZY, orphanRemoval = true)
    private List<SocialLink> link=new ArrayList<>(); 
}

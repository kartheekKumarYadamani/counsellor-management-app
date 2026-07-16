package org.belenits.counsellormanagementapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "counsellors")
@Getter
@Setter
public class Counsellor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer counsellorId;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    private Long phoneNo;

    private Boolean active=true;

    @OneToMany(mappedBy = "counsellor",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Enquiry> enquiries = new ArrayList<>();

}
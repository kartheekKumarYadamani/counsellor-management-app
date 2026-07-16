package org.belenits.counsellormanagementapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="enquiries")
@Getter
@Setter
public class Enquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer enqId;

    private String name;

    @Column(unique = true)
    private String email;

    private Long phoneNo;

    @Enumerated(EnumType.STRING)
    private Status status=Status.OPEN;

    @Enumerated(EnumType.STRING)
    private CourseMode courseMode;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name="enquiry_courses",
            joinColumns=@JoinColumn(name="enq_id"),
            inverseJoinColumns=@JoinColumn(name="course_id")
    )
    private List<Course> courses=new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="counsellor_id")
    private Counsellor counsellor;

}
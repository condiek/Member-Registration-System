package com.example.assesmenttwo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="dependant")
public class DependantModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long systemId;

    @NotBlank
    @Column
    private String firstName;

    @NotBlank
    @Column
    private String lastName;

    @Column(unique = true, nullable = true)
    private String dependantPhoneNumber;

    @ManyToOne
    @JoinColumn(name="member_id")
    private MemberModel member;

}

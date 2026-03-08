package com.example.assesmenttwo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="member")
public class MemberModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long systemId;

    @NotBlank
    @Column(nullable = false)
    private String firstName;

    @NotBlank
    @Column(nullable = false)
    private String lastName;

    @NotNull
    @Column(unique = true, nullable = false)
    private String memberNationalId;

    @NotNull
    @Column(unique = true, nullable = false)
    private String memberPhoneNumber;

    @ManyToOne
    @JoinColumn(name = "nextofkin_id", nullable = false)
    private NextOfKinModel nextOfKin;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DependantModel> dependant = new ArrayList<>();
}
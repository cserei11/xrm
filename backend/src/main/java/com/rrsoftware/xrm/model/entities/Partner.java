package com.rrsoftware.xrm.model.entities;

import com.rrsoftware.xrm.model.enums.PartnerStatus;
import com.rrsoftware.xrm.model.enums.Qualification;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "partners")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE partners SET deleted = true WHERE id = ? AND version = ?")
@SQLRestriction("deleted = false")
public class Partner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String taxNumber;

    @Column(nullable = false)
    private String headquarters;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PartnerStatus status;

    @ElementCollection(targetClass = Qualification.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "partner_qualifications", joinColumns = @JoinColumn(name = "partner_id"))
    @Enumerated(EnumType.STRING)
    private Set<Qualification> qualifications = new HashSet<>();

    @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Activity> activities = new HashSet<>();

    @Version
    private Long version;

    @Column(nullable = false)
    private boolean deleted = false;
}
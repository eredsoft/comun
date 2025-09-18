package com.s2i.comun.entities;

import com.s2i.comun.entities.base.Auditable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "addresses")
public class Address extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "address")
    private String address;

    @Column(name = "number")
    private String number;

    @Column(name = "complement")
    private String complement;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "country_id")
    private Long countryId;

    @Column(name = "community_id")
    private Long communityId;

    @Column(name = "province_id")
    private Long provinceId;

    @Column(name = "city_id")
    private Long cityId;

    @Column(name = "city_description")
    private String cityDescription;

    @Column(name = "other")
    private String other;

    @Column(name = "delete_by")
    private String deleteBy;

    @Column(name = "delete_on")
    private Instant deleteOn;

}

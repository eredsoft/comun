package com.s2i.comun.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_cities")
@IdClass(VwCityPk.class)
public class VwCity {
    @Id
    @Column(name = "id")
    private Long id;

    @Id
    @Column(name = "lang_id")
    private Long langId;

    @Column(name = "code")
    private String code;

    @Column(name = "island_code")
    private String islandCode;

    @Column(name = "municipality_code")
    private String municipalityCode;

    @Column(name = "control_digit")
    private String controlDigit;

    @Column(name = "province_id")
    private Long provinceId;

    @Column(name = "province")
    private String province;

    @Column(name = "description")
    private String description;

}

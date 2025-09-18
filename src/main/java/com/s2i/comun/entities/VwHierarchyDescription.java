package com.s2i.comun.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

/**
 * Mapping for DB view
 */
@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_hierarchy_descriptions")
public class VwHierarchyDescription {

    @Id
    @Column(name = "city_id")
    private Long cityId;

    @Column(name = "city_name")
    private String cityName;

    @Column(name = "province_name")
    private String provinceName;

    @Column(name = "community_name")
    private String communityName;

    @Column(name = "country_name")
    private String countryName;

    @Column(name = "lang_id")
    private Long langId;

}

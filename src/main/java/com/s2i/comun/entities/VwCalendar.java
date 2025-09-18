package com.s2i.comun.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_calendars")
@IdClass(VwCalendarPk.class)
public class VwCalendar {
    @Id
    @Column(name = "id")
    private Long id;

    @Id
    @Column(name = "lang_id")
    private Long langId;

    @Column(name = "country_id")
    private Long countryId;

    @Column(name = "country")
    private String country;

    @Column(name = "community_id")
    private Long communityId;

    @Column(name = "community")
    private String community;

    @Column(name = "province_id")
    private Long provinceId;

    @Column(name = "province")
    private String province;

    @Column(name = "city_id")
    private Long cityId;

    @Column(name = "city")
    private String city;

    @Column(name = "description")
    private String description;

}

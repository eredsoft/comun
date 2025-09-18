package com.s2i.comun.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_calendar_detail")
@IdClass(VwCalendarDetailPk.class)
public class VwCalendarDetail {
    @Id
    @Column(name = "id")
    private Long id;

    @Id
    @Column(name = "lang_id")
    private Long langId;

    @Column(name = "year")
    private Integer year;

    @Column(name = "calendar_id")
    private Long calendarId;

    @Column(name = "calendar")
    private String calendar;

    @Column(name = "holiday_id")
    private Long holidayId;

    @Column(name = "holiday")
    private String holiday;

    @Column(name = "holiday_type_id")
    private Long holidayTypeId;

    @Column(name = "holiday_type")
    private String holidayType;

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

}

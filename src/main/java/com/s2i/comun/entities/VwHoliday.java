package com.s2i.comun.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

import java.time.Instant;

@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_holidays")
@IdClass(VwHolidayPk.class)
public class VwHoliday {
    @Id
    @Column(name = "id")
    private Long id;

    @Id
    @Column(name = "lang_id")
    private Long langId;

    @Column(name = "holiday_type_id")
    private Long holidayTypeId;

    @Column(name = "holiday_type")
    private String holidayType;

    @Column(name = "holiday_date")
    private Instant holidayDate;

    @Column(name = "description")
    private String description;

}

package com.s2i.comun.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_holiday_types")
@IdClass(VwHolidayTypePk.class)
public class VwHolidayType {
    @Id
    @Column(name = "id")
    private Long id;

    @Id
    @Column(name = "lang_id")
    private Long langId;

    @Column(name = "description")
    private String description;

}

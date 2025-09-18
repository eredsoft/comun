package com.s2i.comun.entities;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class VwHolidayPk implements Serializable {
    private Long id;
    private Long langId;
}

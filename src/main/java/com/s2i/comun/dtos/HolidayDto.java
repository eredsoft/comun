package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HolidayDto {
    private Long id;
    private Long langId;
    private Long holidayTypeId;
    private String holidayType;
    private Instant holidayDate;
    private String description;
}

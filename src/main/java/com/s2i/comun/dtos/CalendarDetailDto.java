package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalendarDetailDto {
    private Long id;
    private Long langId;
    private Integer year;
    private Long calendarId;
    private String calendar;
    private Long holidayId;
    private String holiday;
    private Long holidayTypeId;
    private String holidayType;
    private Long countryId;
    private String country;
    private Long communityId;
    private String community;
    private Long provinceId;
    private String province;
    private Long cityId;
    private String city;
}

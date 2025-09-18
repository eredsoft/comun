package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalendarDto {
    private Long id;
    private Long langId;
    private Long countryId;
    private String country;
    private Long communityId;
    private String community;
    private Long provinceId;
    private String province;
    private Long cityId;
    private String city;
    private String description;
}

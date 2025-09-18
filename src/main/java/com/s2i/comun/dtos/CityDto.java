package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CityDto {
    private Long id;
    private Long langId;
    private String code;
    private Long provinceId;
    private String province;
    private String description;
}

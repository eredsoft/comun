package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountryDto implements Serializable {
    private Long id;
    private Long langId;
    private String alpha2;
    private String alpha3;
    private String isoCode;
    private String description;
}

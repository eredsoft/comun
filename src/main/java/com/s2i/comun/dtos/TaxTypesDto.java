package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxTypesDto {
    private Long id;
    private Long langId;
    private String code;
    private String name;
    private Double percentage;
}

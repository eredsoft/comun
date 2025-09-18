package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDto {
    private Long id;
    private Long langId;
    private String address;
    private String number;
    private String complement;
    private String postalCode;
    private Long countryId;
    private String country;
    private Long communityId;
    private String community;
    private Long provinceId;
    private String province;
    private Long cityId;
    private String city;
    private String cityDescription;
    private String other;
}

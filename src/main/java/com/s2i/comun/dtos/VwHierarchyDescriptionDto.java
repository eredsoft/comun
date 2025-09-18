package com.s2i.comun.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class VwHierarchyDescriptionDto implements Serializable {

    private Long cityId;
    private String cityName;
    private String provinceName;
    private String communityName;
    private String countryName;
    private Long langId;

}

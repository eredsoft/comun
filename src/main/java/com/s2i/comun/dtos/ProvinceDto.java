package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProvinceDto implements Serializable {
    private Long id;
    private Long langId;
    private String code;
    private Long communityId;
    private String community;
    private String description;

}

package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentTypeDto {
    private Long id;
    private Long langId;
    private String description;
}

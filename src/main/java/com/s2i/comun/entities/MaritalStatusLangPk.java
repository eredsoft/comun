package com.s2i.comun.entities;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MaritalStatusLangPk implements Serializable {
    public Long id;
    public Long langId;
}

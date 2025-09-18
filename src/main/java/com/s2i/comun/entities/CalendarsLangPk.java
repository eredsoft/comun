package com.s2i.comun.entities;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class CalendarsLangPk implements Serializable {
    public Long id;
    public Long langId;
}

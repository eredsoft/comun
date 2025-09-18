package com.s2i.comun.entities;

import lombok.*;
import org.hibernate.Hibernate;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LanguageLangPk implements Serializable {
    @Serial
    private static final long serialVersionUID = -5235659655387306326L;

    private Long id;

    private Long langId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        LanguageLangPk entity = (LanguageLangPk) o;
        return Objects.equals(this.id, entity.id) &&
                Objects.equals(this.langId, entity.langId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, langId);
    }

}

package com.s2i.comun.entities;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrenciesLangPk implements Serializable {
    @Serial
    private static final long serialVersionUID = -8788353261252873937L;

    private Long id;

    private Long langId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CurrenciesLangPk that = (CurrenciesLangPk) o;
        return Objects.equals(id, that.id) && Objects.equals(langId, that.langId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, langId);
    }
}

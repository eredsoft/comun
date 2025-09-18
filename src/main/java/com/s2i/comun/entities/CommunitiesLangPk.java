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
public class CommunitiesLangPk implements Serializable {
    @Serial
    private static final long serialVersionUID = 800263119506215794L;

    private Long id;

    private Long langId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CommunitiesLangPk that = (CommunitiesLangPk) o;
        return Objects.equals(id, that.id) && Objects.equals(langId, that.langId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, langId);
    }
}

package com.s2i.comun.entities;

import com.s2i.comun.entities.base.Auditable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.AuditOverride;
import org.hibernate.envers.Audited;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "countries_lang")
@AuditOverride(forClass = Auditable.class)
@Audited
@EntityListeners(AuditingEntityListener.class)
@IdClass(CountriesLangPk.class)
public class CountriesLang extends Auditable {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Id
    @Column(name = "lang_id", nullable = false)
    private Long langId;

    @Column(name = "description")
    private String description;

}

package com.s2i.comun.entities;

import com.s2i.comun.entities.base.Auditable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.AuditOverride;
import org.hibernate.envers.Audited;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "provinces_lang")
@AuditOverride(forClass = Auditable.class)
@Audited
@EntityListeners(AuditingEntityListener.class)
@IdClass(ProvincesLangPk.class)
public class ProvincesLang extends Auditable {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Id
    @Column(name = "lang_id", nullable = false)
    private Long langId;

    @Column(name = "description")
    private String description;

}

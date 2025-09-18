package com.s2i.comun.entities;

import com.s2i.comun.entities.base.Auditable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.AuditOverride;
import org.hibernate.envers.Audited;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "language")
@AuditOverride(forClass = Auditable.class)
@Audited
@EntityListeners(AuditingEntityListener.class)
public class Language extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "locale")
    private String locale;

    @Column(name = "delete_by")
    private String deleteBy;

    @Column(name = "delete_on")
    private LocalDate deleteOn;
}

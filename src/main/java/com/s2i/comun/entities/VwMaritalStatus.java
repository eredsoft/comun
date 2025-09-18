package com.s2i.comun.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_marital_status")
@IdClass(VwMaritalStatusPk.class)
public class VwMaritalStatus {
    @Id
    @Column(name = "id")
    private Long id;

    @Id
    @Column(name = "lang_id")
    private Long langId;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

}

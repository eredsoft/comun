package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwGender;
import com.s2i.comun.entities.VwGenderPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwGenderRepository extends JpaRepository<VwGender, VwGenderPk> {
    List<VwGender> findAllByLangId(Long langId);
}

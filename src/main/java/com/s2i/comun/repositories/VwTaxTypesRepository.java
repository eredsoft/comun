package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwTaxTypes;
import com.s2i.comun.entities.VwTaxTypesPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwTaxTypesRepository extends JpaRepository<VwTaxTypes, VwTaxTypesPk> {
    List<VwTaxTypes> findAllByLangId(Long langId);
}

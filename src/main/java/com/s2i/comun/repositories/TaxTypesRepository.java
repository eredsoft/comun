package com.s2i.comun.repositories;

import com.s2i.comun.entities.TaxTypes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaxTypesRepository extends JpaRepository<TaxTypes, Long> {
}

package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwCountry;
import com.s2i.comun.entities.VwCountryPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwCountryRepository extends JpaRepository<VwCountry, VwCountryPk> {
    List<VwCountry> findAllByLangId(Long langId);
}

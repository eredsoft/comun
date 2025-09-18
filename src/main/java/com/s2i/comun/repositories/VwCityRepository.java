package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwCity;
import com.s2i.comun.entities.VwCityPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwCityRepository extends JpaRepository<VwCity, VwCityPk> {
    List<VwCity> findAllByLangId(Long langId);
    List<VwCity> findAllByProvinceIdAndLangId(Long provinceId, Long langId);
}

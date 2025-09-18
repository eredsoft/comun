package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwProvince;
import com.s2i.comun.entities.VwProvincePk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwProvinceRepository extends JpaRepository<VwProvince, VwProvincePk> {
    List<VwProvince> findAllByLangId(Long langId);
    List<VwProvince> findAllByCommunityIdAndLangId(Long communityId, Long langId);
}

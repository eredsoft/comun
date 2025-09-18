package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwCommunity;
import com.s2i.comun.entities.VwCommunityPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwCommunityRepository extends JpaRepository<VwCommunity, VwCommunityPk> {
    List<VwCommunity> findAllByLangId(Long langId);
    List<VwCommunity> findAllByCountryIdAndLangId(Long countryId, Long langId);
}

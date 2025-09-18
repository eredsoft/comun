package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwHierarchyDescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VwHierarchyDescriptionRepository extends JpaRepository<VwHierarchyDescription, Long> {

    VwHierarchyDescription findByCityIdAndLangId(Long cityId, Long langId);


}

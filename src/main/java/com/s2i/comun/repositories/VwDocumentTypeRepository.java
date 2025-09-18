package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwDocumentType;
import com.s2i.comun.entities.VwDocumentTypePk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwDocumentTypeRepository extends JpaRepository<VwDocumentType, VwDocumentTypePk> {
    List<VwDocumentType> findByLangId(Long langId);
}

package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwMaritalStatus;
import com.s2i.comun.entities.VwMaritalStatusPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwMaritalStatusRepository extends JpaRepository<VwMaritalStatus, VwMaritalStatusPk> {
    List<VwMaritalStatus> findAllByLangId(Long langId);
}

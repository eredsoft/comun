package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwAddress;
import com.s2i.comun.entities.VwAddressPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwAddressRepository extends JpaRepository<VwAddress, VwAddressPk> {
    List<VwAddress> findAllByLangId(Long langId);
    List<VwAddress> findByIdInAndLangId(List<Long> ids, Long langId);
}

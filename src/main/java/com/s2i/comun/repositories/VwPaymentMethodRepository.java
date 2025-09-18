package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwPaymentMethod;
import com.s2i.comun.entities.VwPaymentMethodPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VwPaymentMethodRepository extends JpaRepository<VwPaymentMethod, VwPaymentMethodPk> {
    List<VwPaymentMethod> findAllByLangId(Long id);
    Optional<VwPaymentMethod> findById(Long id);
}

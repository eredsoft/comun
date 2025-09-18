package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwCurrency;
import com.s2i.comun.entities.VwCurrencyPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwCurrencyRepository extends JpaRepository<VwCurrency, VwCurrencyPk> {
    List<VwCurrency> findAllByLangId(Long langId);
}

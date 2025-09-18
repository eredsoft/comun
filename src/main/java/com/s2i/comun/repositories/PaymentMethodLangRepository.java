package com.s2i.comun.repositories;

import com.s2i.comun.entities.PaymentMethodsLang;
import com.s2i.comun.entities.PaymentMethodsLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentMethodLangRepository extends JpaRepository<PaymentMethodsLang, PaymentMethodsLangPk> {
}

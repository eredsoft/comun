package com.s2i.comun.repositories;

import com.s2i.comun.entities.CommunitiesLang;
import com.s2i.comun.entities.CommunitiesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunityLangRepository extends JpaRepository<CommunitiesLang, CommunitiesLangPk> {
}

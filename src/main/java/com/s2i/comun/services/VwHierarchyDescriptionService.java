package com.s2i.comun.services;

import com.s2i.comun.dtos.VwHierarchyDescriptionDto;

public interface VwHierarchyDescriptionService {

    VwHierarchyDescriptionDto getByCityIdAndLangId(Long cityId, Long langId);

}

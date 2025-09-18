package com.s2i.comun.services;

import com.s2i.comun.dtos.VwHierarchyDescriptionDto;
import com.s2i.comun.repositories.VwHierarchyDescriptionRepository;
import com.s2i.comun.utils.ConversionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class VwHierarchyDescriptionServiceImpl implements VwHierarchyDescriptionService {

    private final VwHierarchyDescriptionRepository vwHierarchyDescriptionRepository;
    private final ConversionService conversionService;

    @Override
    @Transactional(readOnly = true)
    public VwHierarchyDescriptionDto getByCityIdAndLangId(Long cityId, Long langId) {

        VwHierarchyDescriptionDto hierarchyDesc = conversionService.convertToDto(vwHierarchyDescriptionRepository.findByCityIdAndLangId(cityId, langId), VwHierarchyDescriptionDto.class);
        if (hierarchyDesc == null) throw new RuntimeException("VwHierarchyDescription not found for cityId: " + cityId + " and langId: " + langId);

        return hierarchyDesc;
    }
}

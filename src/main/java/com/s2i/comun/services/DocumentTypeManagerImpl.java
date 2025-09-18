package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.DocumentTypeDto;
import com.s2i.comun.entities.DocumentType;
import com.s2i.comun.entities.DocumentTypesLang;
import com.s2i.comun.entities.DocumentTypesLangPk;
import com.s2i.comun.entities.VwDocumentTypePk;
import com.s2i.comun.repositories.DocumentTypeLangRepository;
import com.s2i.comun.repositories.DocumentTypeRepository;
import com.s2i.comun.repositories.VwDocumentTypeRepository;
import com.s2i.comun.utils.ConversionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class DocumentTypeManagerImpl implements DocumentTypeManager {
    private final DocumentTypeRepository documentTypeRepository;
    private final DocumentTypeLangRepository documentTypeLangRepository;
    private final VwDocumentTypeRepository vwDocumentTypeRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<DocumentTypeDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwDocumentTypeRepository.findByLangId(langId), DocumentTypeDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentTypeDto getById(Long id, Long langId) {
        final var entity = vwDocumentTypeRepository.findById(new VwDocumentTypePk(id, langId))
                .orElseThrow(() -> new RuntimeException("Document type not found for id: " + id));
        return conversionService.convertToDto(entity, DocumentTypeDto.class);
    }

    @Override
    public DocumentTypeDto save(DocumentTypeDto documentTypeDto, Long langId) {
        if (documentTypeDto == null) return null;
        final var documentTypeSaved = documentTypeRepository.saveAndFlush(conversionService.convertToEntity(documentTypeDto, DocumentType.class));
        documentTypeDto.setId(documentTypeSaved.getId());
        saveOrUpdateLang(documentTypeDto, langId);
        return getById(documentTypeDto.getId(), documentTypeDto.getLangId());
    }

    @Override
    public DocumentTypeDto addOrReplaceLang(DocumentTypeDto documentTypeDto, Long langId) {
        if (documentTypeDto == null) return null;
        saveOrUpdateLang(documentTypeDto, langId);
        return getById(documentTypeDto.getId(), documentTypeDto.getLangId());
    }

    private DocumentTypesLang saveOrUpdateLang(DocumentTypeDto documentTypeDto, Long langId) {
        if (documentTypeDto == null) return null;
        if (documentTypeDto.getLangId() == null) documentTypeDto.setLangId(langId);
        final var entity = documentTypeLangRepository
                .findById(new DocumentTypesLangPk(documentTypeDto.getId(), documentTypeDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(documentTypeDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(documentTypeDto, DocumentTypesLang.class));
        return documentTypeLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        documentTypeRepository.findById(id).ifPresent(documentType -> {
            documentType.setDeleteOn(Instant.now());
            documentType.setDeleteBy(authService.getPrincipalSub());
            documentTypeRepository.save(documentType);
        });
    }

}

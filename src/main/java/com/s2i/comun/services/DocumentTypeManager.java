package com.s2i.comun.services;

import com.s2i.comun.dtos.DocumentTypeDto;

import java.util.List;

public interface DocumentTypeManager {
    List<DocumentTypeDto> getAll(Long langId);
    DocumentTypeDto getById(Long id, Long langId);
    DocumentTypeDto save(DocumentTypeDto documentTypeDto, Long langId);
    DocumentTypeDto addOrReplaceLang(DocumentTypeDto documentTypeDto, Long langId);
    void delete(Long id);
}

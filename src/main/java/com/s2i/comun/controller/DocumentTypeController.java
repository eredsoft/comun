package com.s2i.comun.controller;

import com.s2i.comun.dtos.DocumentTypeDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.DocumentTypeManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/document-types")
@Slf4j
@RequiredArgsConstructor
public class DocumentTypeController {

    private final DocumentTypeManager documentTypeManager;

    @GetMapping
    public JsonResponse<List<DocumentTypeDto>> getAll(Long langId) {
        try {
            final var result = documentTypeManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<DocumentTypeDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = documentTypeManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<DocumentTypeDto> save(@RequestBody DocumentTypeDto documentTypeDto, Long langId) {
        try {
            final var result = documentTypeManager.save(documentTypeDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<DocumentTypeDto> addOrReplaceLang(@RequestBody DocumentTypeDto documentTypeDto, Long langId) {
        try {
            final var result = documentTypeManager.addOrReplaceLang(documentTypeDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<DocumentTypeDto> update(@PathVariable Long id, @RequestBody DocumentTypeDto documentTypeDto, Long langId) {
        try {
            if (documentTypeDto != null && documentTypeDto.getId() == null) documentTypeDto.setId(id);
            final var result = documentTypeManager.save(documentTypeDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            documentTypeManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}

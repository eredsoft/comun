package com.s2i.comun.controller;

import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.dtos.LanguageDto;
import com.s2i.comun.services.LanguageManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/languages")
@Slf4j
@RequiredArgsConstructor
public class LanguageController {

    private final LanguageManager languageManager;

    @GetMapping
    public JsonResponse<List<LanguageDto>> getAllActives(Long langId) {
        try {
            final var result = languageManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error recuperando los idiomas activos: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<LanguageDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = languageManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error recuperando el idioma por id: {}", id, e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/by-locale")
    public JsonResponse<LanguageDto> getByLocale(Locale locale, Long langId) {
        try {
            final var result = languageManager.getLanguageByLocale(locale.toLanguageTag(), langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error recuperando el idioma por locale: {}, {}",
                    locale != null ? locale.toLanguageTag() : "", e.getMessage());
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<LanguageDto> save(@RequestBody LanguageDto languageDto, Long langId) {
        try {
            final var result = languageManager.save(languageDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error guardando el idioma: {}", e.getMessage());
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<LanguageDto> saveLang(@RequestBody LanguageDto languageDto, Long langId) {
        try {
            final var result = languageManager.addOrReplaceLang(languageDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error guardando el idioma(lang): {}", e.getMessage());
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<LanguageDto> update(@PathVariable Long id, @RequestBody LanguageDto languageDto, Long langId) {
        try {
            if (languageDto != null && languageDto.getId() == null) languageDto.setId(id);
            final var languageUpdated = languageManager.updateLanguage(languageDto, langId);
            return JsonResponse.ok(languageUpdated);
        } catch (Exception e) {
            log.error("Error actualizando el idioma: {}", e.getMessage());
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> deelte(@PathVariable Long id) {
        try {
            languageManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error eliminando el idioma: {}", e.getMessage());
            return JsonResponse.error(e.getMessage());
        }
    }

}


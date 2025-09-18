package com.s2i.comun.controller;

import com.s2i.comun.dtos.AddressDto;
import com.s2i.comun.dtos.IdLongListDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.AddressManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
@Slf4j
@RequiredArgsConstructor
public class AddressController {

    private final AddressManager addressManager;

    @GetMapping
    public JsonResponse<List<AddressDto>> getAll(Long langId) {
        try {
            final var result = addressManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/sublist")
    public JsonResponse<List<AddressDto>> getSubList(@RequestBody IdLongListDto idList, Long langId) {
        try {
            final var result = addressManager.getByIdList(idList.getIdList(), langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<AddressDto> getById(@PathVariable Long id, Long  langId) {
        try {
            final var result = addressManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<AddressDto> save(@RequestBody AddressDto addressDto, Long langId) {
        try {
            final var result = addressManager.save(addressDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<AddressDto> update(@PathVariable Long id, @RequestBody AddressDto addressDto, Long langId) {
        try {
            if (addressDto != null && addressDto.getId() == null) addressDto.setId(id);
            final var result = addressManager.save(addressDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            addressManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
}

package com.s2i.comun.services;

import com.s2i.comun.dtos.AddressDto;

import java.util.List;

public interface AddressManager {
    List<AddressDto> getAll(Long langId);
    List<AddressDto> getByIdList(List<Long> idList, Long langId);
    AddressDto getById(Long id, Long langId);
    AddressDto save(AddressDto addressDto, Long langId);
    void delete(Long id);
}

package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.AddressDto;
import com.s2i.comun.entities.Address;
import com.s2i.comun.entities.VwAddressPk;
import com.s2i.comun.repositories.AddressRepository;
import com.s2i.comun.repositories.VwAddressRepository;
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
public class AddressManagerImpl implements AddressManager {
    private final AddressRepository addressRepository;
    private final VwAddressRepository vwAddressRepository;
    private final ConversionService conversionService;
    private final AuthService authService;


    @Override
    @Transactional(readOnly = true)
    public List<AddressDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwAddressRepository.findAllByLangId(langId), AddressDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AddressDto> getByIdList(List<Long> idList, Long langId) {
        return conversionService.convertListToDto(vwAddressRepository.findByIdInAndLangId(idList, langId), AddressDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public AddressDto getById(Long id, Long langId) {
        final var entity = vwAddressRepository.findById(new VwAddressPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Address not found for id: " + id));
        return conversionService.convertToDto(entity, AddressDto.class);
    }

    @Override
    public AddressDto save(AddressDto addressDto, Long langId) {
        if (addressDto == null) return null;
        final var addressSaved = addressRepository.saveAndFlush(conversionService.convertToEntity(addressDto, Address.class));
        addressDto.setId(addressSaved.getId());
        return getById(addressSaved.getId(), addressDto.getLangId() != null ? addressDto.getLangId() : langId);
    }

    @Override
    public void delete(Long id) {
        addressRepository.findById(id).ifPresent(address -> {
            address.setDeleteOn(Instant.now());
            address.setDeleteBy(authService.getPrincipalSub());
            addressRepository.save(address);
        });
    }

}

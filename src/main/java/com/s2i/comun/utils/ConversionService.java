package com.s2i.comun.utils;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConversionService {

	private final ModelMapper modelMapper;

	public ConversionService(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	public <D, T> D convertToDto(T entity, Class<D> dtoClass) {
		return modelMapper.map(entity, dtoClass);
	}

	public <D, T> T convertToEntity(D dto, Class<T> entityClass) {
		return modelMapper.map(dto, entityClass);
	}

	public <D, T> List<D> convertListToDto(List<T> entityList, Class<D> dtoClass) {
		return entityList.stream()
				.map(entity -> convertToDto(entity, dtoClass))
				.collect(Collectors.toList());
	}

	public <D, T> List<T> convertListToEntity(List<D> dtoList, Class<T> entityClass) {
		return dtoList.stream()
				.map(dto -> convertToEntity(dto, entityClass))
				.collect(Collectors.toList());
	}

}

package com.github.MarcusDev01.checkpoint.parte2.dto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.github.MarcusDev01.checkpoint.parte2.model.Oscar;

@Component
public class OscarMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Oscar toModel(OscarCreateRequest dto) {
        return modelMapper.map(dto, Oscar.class);
    }

    public OscarResponse toDto(Oscar entity) {
        return modelMapper.map(entity, OscarResponse.class);
    }

    public Oscar toModel(Long id, OscarUpdateRequest dto) {
        Oscar oscar = modelMapper.map(dto, Oscar.class);
        oscar.setId(id);
        return oscar;
    }
}

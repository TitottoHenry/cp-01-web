package com.github.MarcusDev01.checkpoint.parte2.dto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.github.MarcusDev01.checkpoint.parte2.model.Emissora;

@Component
public class EmissoraMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Emissora toModel(EmissoraCreateRequest dto) {
        return modelMapper.map(dto, Emissora.class);
    }

    public EmissoraResponse toDto(Emissora entity) {
        return modelMapper.map(entity, EmissoraResponse.class);
    }

    public Emissora toModel(Long id, EmissoraUpdateRequest dto) {
        Emissora emissora = modelMapper.map(dto, Emissora.class);
        emissora.setId(id);
        return emissora;
    }
}

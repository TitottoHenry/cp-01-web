package com.github.MarcusDev01.checkpoint.parte2.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.MarcusDev01.checkpoint.parte2.dto.EmissoraCreateRequest;
import com.github.MarcusDev01.checkpoint.parte2.dto.EmissoraMapper;
import com.github.MarcusDev01.checkpoint.parte2.dto.EmissoraResponse;
import com.github.MarcusDev01.checkpoint.parte2.dto.EmissoraUpdateRequest;
import com.github.MarcusDev01.checkpoint.parte2.model.Emissora;
import com.github.MarcusDev01.checkpoint.parte2.service.EmissoraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/${api.version}/emissoras")
public class ControllerEmissora {

    @Autowired
    private EmissoraService service;

    @Autowired
    private EmissoraMapper emissoraMapper;

    @PostMapping
    public ResponseEntity<EmissoraResponse> salvar(@Valid @RequestBody EmissoraCreateRequest dtoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(emissoraMapper.toDto(
                service.createOrUpdate(
                        emissoraMapper.toModel(dtoRequest)
                )
        ));
    }

    @GetMapping
    public ResponseEntity<List<EmissoraResponse>> listar() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(emissora -> emissoraMapper.toDto(emissora))
                        .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmissoraResponse> buscar(@PathVariable Long id) {
        return service
                .findById(id)
                .map(emissora -> emissoraMapper.toDto(emissora))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmissoraResponse> atualizar(@PathVariable Long id,
                                                        @RequestBody EmissoraUpdateRequest dtoRequest) {
        if (service.findById(id).isPresent()) {
            Emissora emissora = emissoraMapper.toModel(id, dtoRequest);
            return ResponseEntity.ok(emissoraMapper.toDto(
                    service.createOrUpdate(emissora)));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (service.findById(id).isPresent()) {
            service.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

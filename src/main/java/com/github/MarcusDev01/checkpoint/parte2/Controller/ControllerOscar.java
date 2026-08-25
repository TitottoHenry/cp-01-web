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

import com.github.MarcusDev01.checkpoint.parte2.dto.OscarCreateRequest;
import com.github.MarcusDev01.checkpoint.parte2.dto.OscarMapper;
import com.github.MarcusDev01.checkpoint.parte2.dto.OscarResponse;
import com.github.MarcusDev01.checkpoint.parte2.dto.OscarUpdateRequest;
import com.github.MarcusDev01.checkpoint.parte2.model.Oscar;
import com.github.MarcusDev01.checkpoint.parte2.service.OscarService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/${api.version}/oscars")
public class ControllerOscar {

    @Autowired
    private OscarService service;

    @Autowired
    private OscarMapper oscarMapper;

    @PostMapping
    public ResponseEntity<OscarResponse> salvar(@Valid @RequestBody OscarCreateRequest dtoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(oscarMapper.toDto(
                service.createOrUpdate(
                        oscarMapper.toModel(dtoRequest)
                )
        ));
    }

    @GetMapping
    public ResponseEntity<List<OscarResponse>> listar() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(oscar -> oscarMapper.toDto(oscar))
                        .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OscarResponse> buscar(@PathVariable Long id) {
        return service
                .findById(id)
                .map(oscar -> oscarMapper.toDto(oscar))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<OscarResponse> atualizar(@PathVariable Long id,
                                                     @RequestBody OscarUpdateRequest dtoRequest) {
        if (service.findById(id).isPresent()) {
            Oscar oscar = oscarMapper.toModel(id, dtoRequest);
            return ResponseEntity.ok(oscarMapper.toDto(
                    service.createOrUpdate(oscar)));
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

package com.github.MarcusDev01.checkpoint.parte2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.MarcusDev01.checkpoint.parte2.model.Emissora;
import com.github.MarcusDev01.checkpoint.parte2.repository.EmissoraRepository;

@Service
public class EmissoraService {
    @Autowired
    private EmissoraRepository repository;

    public Emissora createOrUpdate(Emissora emissora) {
        return repository.save(emissora);
    }

    public Optional<Emissora> findById(Long id) {
        return repository.findById(id);
    }

    public List<Emissora> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

}

package com.github.MarcusDev01.checkpoint.parte2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.MarcusDev01.checkpoint.parte2.model.Oscar;
import com.github.MarcusDev01.checkpoint.parte2.repository.OscarRepository;

@Service
public class OscarService {
    @Autowired
    private OscarRepository repository;

    public Oscar createOrUpdate(Oscar oscar) {
        return repository.save(oscar);
    }

    public Optional<Oscar> findById(Long id) {
        return repository.findById(id);
    }

    public List<Oscar> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

}

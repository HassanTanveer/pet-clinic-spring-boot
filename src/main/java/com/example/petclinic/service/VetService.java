package com.example.petclinic.service;

import com.example.petclinic.model.Vet;
import com.example.petclinic.repository.VetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VetService {
    private final VetRepository vetRepository;

    public VetService(VetRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    public List<Vet> findAll() {
        return vetRepository.findAll();
    }

    public Vet findById(Long id) {
        return vetRepository.findById(id).orElse(null);
    }

    public Vet save(Vet vet) {
        return vetRepository.save(vet);
    }

    public void delete(Long id) {
        vetRepository.deleteById(id);
    }
}

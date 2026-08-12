package com.example.demo.services;

import com.example.demo.entities.Nutricionista;
import com.example.demo.repositories.NutricionistaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NutricionistaService {
    public final NutricionistaRepository nutricionistaRepo;

    @Transactional(readOnly = true)
    public List<Nutricionista> encontrarTodosNutricionistas(){
        return nutricionistaRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Nutricionista> encontrarNutricionistaPorId(Long idUsuario){
        return nutricionistaRepo.findById(idUsuario);
    }

    @Transactional
    public Nutricionista guardarNutricionista(Nutricionista nutricionista){
        return nutricionistaRepo.save(nutricionista);
    }

    @Transactional
    public void eliminarNutricionista(Long idUsuario){
        nutricionistaRepo.deleteById(idUsuario);
    }

}

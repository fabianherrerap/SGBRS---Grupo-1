package com.example.demo.services;


import com.example.demo.entities.Alimento;
import com.example.demo.repositories.AlimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlimentoService {

    private final AlimentoRepository alimentoRepository;

    @Transactional(readOnly = true)
    public List<Alimento> listarAlimentos() {
        return alimentoRepository.findAll();
    }

}

package com.example.demo.services;

import org.springframework.stereotype.Service;
import com.example.demo.repositories.ValoracionRepository;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Valoracion;
import org.springframework.data.domain.Limit; // Importación clave

import java.util.List;

@Service
public class ValoracionService {
    /* inyectar repository */
    private final ValoracionRepository valoracionRepo;

    public ValoracionService(ValoracionRepository valoracionRepo) {
        this.valoracionRepo = valoracionRepo;
    }

    public List<Valoracion> obtenerUltimasValoraciones(Long UsuarioId){


        // Utilizamos el método del repositorio para obtener las últimas valoraciones
        
        return valoracionRepo.findTop7ByDeportista_IdUsuarioOrderByFechaDesc(UsuarioId);
    }

}

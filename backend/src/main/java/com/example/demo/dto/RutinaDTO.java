package com.example.demo.dto;

import java.util.List;
import com.example.demo.entities.Rutina;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RutinaDTO {

    private List<Rutina> rutinas;
    private int duracionEstimada;

    public List<Rutina> getRutinas() {
        return this.rutinas;
    }

}

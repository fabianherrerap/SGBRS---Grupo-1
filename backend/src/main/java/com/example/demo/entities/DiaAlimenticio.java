package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table(name = "dia_alimenticio")
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class DiaAlimenticio {
    @Id
    @Column(name = "idDiaAlimenticio")
    private int idDiaAlimenticio;

}

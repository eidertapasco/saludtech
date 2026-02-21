package com.health.saludTech.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "medicos")
public class MedicoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) /*GenerationType.AUTO*/
    private Long medico;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String identificacion;

    private String telefono;

    @Column(nullable = false)
    private String especialidad;
}

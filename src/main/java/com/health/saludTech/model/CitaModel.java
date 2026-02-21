package com.health.saludTech.model;

import com.health.saludTech.enums.EstadoCita;
import com.health.saludTech.enums.TipoCita;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "citas")
public class CitaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoCita tipo;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING) //JPA guarda los Enums como números esta anotacion los convierte al STRING real
    private EstadoCita estado;

    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medico", nullable = false) //se usa para definir una columna que actúa como clave foránea en una relación entre entidades
    private MedicoModel medico;

    @ManyToOne(fetch = FetchType.LAZY) //carga peresoza, solo crea un proxy (objeto de mentira que solo tiene el id)
    @JoinColumn(name = "id_paciente", nullable = false)
    private PacienteModel paciente;

}

package com.cohorte11.aerolineaProyecto.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name= "vuelos")
public class Vuelo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El origen no puede estar vacío")
    @Column(name ="origen", nullable = false, length = 100)
    private String origen;
    @NotBlank(message = "El destino no puede estar vacío")
    @Column(name ="destino", nullable = false, length = 100)
    private String destino;
    @NotNull(message = "La fecha y hora del vuelo son obligatorias")
    @Future(message = "La fecha del vuelo debe ser en el futuro")
    @Column(nullable = false)
    private LocalDateTime fechaHora;
    @NotNull(message = "El estado del vuelo es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column
    private EstadoVuelo estado;

    public Vuelo() {
    }

    public Vuelo(Long id, String origen, String destino, LocalDateTime fechaHora, EstadoVuelo estado) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public EstadoVuelo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVuelo estado) {
        this.estado = estado;
    }
}

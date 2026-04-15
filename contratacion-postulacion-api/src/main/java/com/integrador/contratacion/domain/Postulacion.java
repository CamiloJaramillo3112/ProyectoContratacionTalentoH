package com.integrador.contratacion.domain;

import java.time.LocalDate;

public class Postulacion {

    private Long id;
    private Long candidatoId;
    private Long vacanteId;
    private LocalDate fechaPostulacion;
    private String estado;

    public Postulacion() {
    }

    public Postulacion(Long id, Long candidatoId, Long vacanteId, LocalDate fechaPostulacion, String estado) {
        this.id = id;
        this.candidatoId = candidatoId;
        this.vacanteId = vacanteId;
        this.fechaPostulacion = fechaPostulacion;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCandidatoId() {
        return candidatoId;
    }

    public void setCandidatoId(Long candidatoId) {
        this.candidatoId = candidatoId;
    }

    public Long getVacanteId() {
        return vacanteId;
    }

    public void setVacanteId(Long vacanteId) {
        this.vacanteId = vacanteId;
    }

    public LocalDate getFechaPostulacion() {
        return fechaPostulacion;
    }

    public void setFechaPostulacion(LocalDate fechaPostulacion) {
        this.fechaPostulacion = fechaPostulacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}

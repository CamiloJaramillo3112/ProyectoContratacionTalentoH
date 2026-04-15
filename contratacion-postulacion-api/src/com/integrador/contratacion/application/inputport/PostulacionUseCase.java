package com.integrador.contratacion.application.inputport;

import com.integrador.contratacion.domain.Postulacion;

import java.util.List;
import java.util.Optional;

public interface PostulacionUseCase {

    Postulacion crearPostulacion(Postulacion postulacion);

    Postulacion actualizarPostulacion(Long id, Postulacion postulacion);

    Optional<Postulacion> obtenerPostulacionPorId(Long id);

    List<Postulacion> obtenerTodas();

    void eliminarPostulacion(Long id);
}

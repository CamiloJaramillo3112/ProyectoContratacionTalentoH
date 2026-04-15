package com.integrador.contratacion.application.outputports;

import com.integrador.contratacion.domain.Postulacion;

import java.util.List;
import java.util.Optional;

public interface PostulacionPersistencePort {

    Postulacion save(Postulacion postulacion);

    Postulacion update(Long id, Postulacion postulacion);

    Optional<Postulacion> findById(Long id);

    List<Postulacion> findAll();

    void deleteById(Long id);
}

package com.integrador.contratacion.application;

import com.integrador.contratacion.application.inputport.PostulacionUseCase;
import com.integrador.contratacion.application.outputports.PostulacionPersistencePort;
import com.integrador.contratacion.domain.Postulacion;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostulacionUseCaseImpl implements PostulacionUseCase {

    private final PostulacionPersistencePort postulacionPersistencePort;

    public PostulacionUseCaseImpl(PostulacionPersistencePort postulacionPersistencePort) {
        this.postulacionPersistencePort = postulacionPersistencePort;
    }

    @Override
    public Postulacion crearPostulacion(Postulacion postulacion) {
        return postulacionPersistencePort.save(postulacion);
    }

    @Override
    public Postulacion actualizarPostulacion(Long id, Postulacion postulacion) {
        return postulacionPersistencePort.update(id, postulacion);
    }

    @Override
    public Optional<Postulacion> obtenerPostulacionPorId(Long id) {
        return postulacionPersistencePort.findById(id);
    }

    @Override
    public List<Postulacion> obtenerTodas() {
        return postulacionPersistencePort.findAll();
    }

    @Override
    public void eliminarPostulacion(Long id) {
        postulacionPersistencePort.deleteById(id);
    }
}

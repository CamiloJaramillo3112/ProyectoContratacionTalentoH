package com.integrador.contratacion.infrastructure.out.adapter;

import com.integrador.contratacion.application.outputports.PostulacionPersistencePort;
import com.integrador.contratacion.domain.Postulacion;
import com.integrador.contratacion.infrastructure.out.entities.PostulacionEntity;
import com.integrador.contratacion.infrastructure.out.mapper.PostulacionMapper;
import com.integrador.contratacion.infrastructure.out.repository.PostulacionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PostulacionRepositoryImpl implements PostulacionPersistencePort {

    private final PostulacionRepository postulacionRepository;
    private final PostulacionMapper postulacionMapper;

    public PostulacionRepositoryImpl(PostulacionRepository postulacionRepository,
                                     PostulacionMapper postulacionMapper) {
        this.postulacionRepository = postulacionRepository;
        this.postulacionMapper = postulacionMapper;
    }

    @Override
    public Postulacion save(Postulacion postulacion) {
        PostulacionEntity saved = postulacionRepository.save(postulacionMapper.toEntity(postulacion));
        return postulacionMapper.toDomain(saved);
    }

    @Override
    public Postulacion update(Long id, Postulacion postulacion) {
        Optional<PostulacionEntity> optionalEntity = postulacionRepository.findById(id);
        if (optionalEntity.isEmpty()) {
            return null;
        }

        PostulacionEntity entity = optionalEntity.get();
        entity.setCandidatoId(postulacion.getCandidatoId());
        entity.setVacanteId(postulacion.getVacanteId());
        entity.setFechaPostulacion(postulacion.getFechaPostulacion());
        entity.setEstado(postulacion.getEstado());

        PostulacionEntity updated = postulacionRepository.save(entity);
        return postulacionMapper.toDomain(updated);
    }

    @Override
    public Optional<Postulacion> findById(Long id) {
        return postulacionRepository.findById(id)
                .map(postulacionMapper::toDomain);
    }

    @Override
    public List<Postulacion> findAll() {
        return postulacionMapper.toDomainList(postulacionRepository.findAll());
    }

    @Override
    public void deleteById(Long id) {
        postulacionRepository.deleteById(id);
    }
}

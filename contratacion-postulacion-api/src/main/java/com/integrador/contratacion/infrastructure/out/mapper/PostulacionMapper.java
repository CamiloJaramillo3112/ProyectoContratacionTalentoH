package com.integrador.contratacion.infrastructure.out.mapper;

import com.integrador.contratacion.domain.Postulacion;
import com.integrador.contratacion.infrastructure.out.entities.PostulacionEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PostulacionMapper {

    Postulacion toDomain(PostulacionEntity entity);

    PostulacionEntity toEntity(Postulacion postulacion);

    List<Postulacion> toDomainList(List<PostulacionEntity> entities);
}

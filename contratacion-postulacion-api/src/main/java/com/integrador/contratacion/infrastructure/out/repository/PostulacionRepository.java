package com.integrador.contratacion.infrastructure.out.repository;

import com.integrador.contratacion.infrastructure.out.entities.PostulacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostulacionRepository extends JpaRepository<PostulacionEntity, Long> {
}

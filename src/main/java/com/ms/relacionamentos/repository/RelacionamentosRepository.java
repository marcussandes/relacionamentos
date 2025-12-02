package com.ms.relacionamentos.repository;

import com.ms.relacionamentos.model.RelacionamentosModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RelacionamentosRepository extends JpaRepository<RelacionamentosModel, UUID> {
}

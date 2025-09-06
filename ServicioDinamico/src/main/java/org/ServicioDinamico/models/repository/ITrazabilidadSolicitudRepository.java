package org.ServicioDinamico.models.repository;

import org.ServicioDinamico.models.entities.Hechos.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITrazabilidadSolicitudRepository extends JpaRepository<Hecho, Long> {
}

package org.ServicioDinamico.models.repository;

import org.ServicioDinamico.models.entities.Hechos.Hecho;
import org.ServicioDinamico.models.entities.Hechos.TrazabilidadHecho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITrazabilidadHechoRepository  extends JpaRepository<TrazabilidadHecho, Long> {
}

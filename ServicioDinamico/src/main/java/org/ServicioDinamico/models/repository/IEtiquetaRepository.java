package org.ServicioDinamico.models.repository;


import org.ServicioDinamico.models.entities.Hechos.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEtiquetaRepository extends JpaRepository<Etiqueta, Long> {
}

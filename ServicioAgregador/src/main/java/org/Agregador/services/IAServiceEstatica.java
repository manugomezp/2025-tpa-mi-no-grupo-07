package org.Agregador.services;

import org.Agregador.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IAServiceEstatica {
    public List<HechoOutputDTO> buscarHechos();

    public HechoOutputDTO buscarHechoPorID(Long hecho_id);
}

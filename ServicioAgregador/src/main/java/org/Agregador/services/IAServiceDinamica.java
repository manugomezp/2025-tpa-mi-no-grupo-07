package org.Agregador.services;

import org.Agregador.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IAServiceDinamica {
    public List<HechoOutputDTO> buscarHechos();

    public HechoOutputDTO buscarHechoPorID(Long hecho_id);
}

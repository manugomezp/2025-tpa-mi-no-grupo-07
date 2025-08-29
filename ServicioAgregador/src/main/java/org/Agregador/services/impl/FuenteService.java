package org.Agregador.services.impl;

import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.RutaFuenteDTO;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.models.repository.impl.FuenteRepository;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.IAServiceProxy;
import org.Agregador.services.IFuenteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuenteService implements IFuenteService {

    private final IFuenteRepository fuenteRepository;
    private final NormalizadorStrings normalizadorStrings;
    IAServiceProxy serviceProxy;
    IAServiceEstatica  serviceEstatica;

    public FuenteService(IAServiceProxy serviceProxy, IAServiceEstatica serviceEstatica, IFuenteRepository fuenteRepository, NormalizadorStrings normalizadorStrings) {
        this.serviceProxy = serviceProxy;
        this.serviceEstatica = serviceEstatica;
        this.fuenteRepository = fuenteRepository;
        this.normalizadorStrings = normalizadorStrings;
    }

    @Override
    public void enviarFuentes() {
        //TODO
    }

    @Override
    public void cargarFuentes(List<RutaFuenteDTO> rutas){
        for(RutaFuenteDTO ruta: rutas){
            TipoFuente tipoFuente = obtenerTipoFuente(normalizadorStrings.normalizar(ruta.getTipo()));
            if(!fuenteRepository.existe(ruta.getRuta())){
                Fuente fuente = new Fuente(tipoFuente, ruta.getRuta());
                fuenteRepository.guardar(fuente);
            }
        }
    }

    public TipoFuente obtenerTipoFuente(String tipo){
        return switch (tipo) {
            case "DINAMICA" -> TipoFuente.DINAMICA;
            case "ESTATICA" -> TipoFuente.ESTATICA;
            case "PROXY" -> TipoFuente.PROXY;
            default -> null;
        };
    }
}

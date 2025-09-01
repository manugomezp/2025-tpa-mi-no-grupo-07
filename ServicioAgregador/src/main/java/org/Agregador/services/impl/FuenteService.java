package org.Agregador.services.impl;

import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.RutaFuenteDTO;
import org.Agregador.models.dtos.output.FuenteDTO;
import org.Agregador.models.dtos.output.RutaFuenteODTO;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.IAServiceProxy;
import org.Agregador.services.IFuenteService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FuenteService implements IFuenteService {

    private final IFuenteRepository fuenteRepository;
    private final NormalizadorStrings normalizadorStrings;
    IAServiceProxy serviceProxy;
    IAServiceEstatica  serviceEstatica;
    IHechoRepository hechoRepository;

    public FuenteService(IAServiceProxy serviceProxy, IAServiceEstatica serviceEstatica, IFuenteRepository fuenteRepository, IHechoRepository   hechoRepository, NormalizadorStrings normalizadorStrings) {
        this.serviceProxy = serviceProxy;
        this.serviceEstatica = serviceEstatica;
        this.fuenteRepository = fuenteRepository;
        this.normalizadorStrings = normalizadorStrings;
        this.hechoRepository = hechoRepository;
    }

    @Override
    public void enviarFuentes(List<RutaFuenteDTO> rutas) {
        List<RutaFuenteODTO> rutasEstatica = rutas.stream()
                .filter(ruta -> obtenerTipoFuente(ruta.getTipo()).equals(TipoFuente.ESTATICA))
                .map(rutaFuenteDTO -> new RutaFuenteODTO(rutaFuenteDTO.getRuta()))
                .toList();
        List<RutaFuenteODTO> rutasProxy = rutas.stream()
                .filter(ruta -> obtenerTipoFuente(ruta.getTipo()).equals(TipoFuente.PROXY))
                .map(rutaFuenteDTO -> new  RutaFuenteODTO(rutaFuenteDTO.getRuta()))
                .toList();
        // A VER... El método enviar fuentes va a terminar de ejecutar y los ...enviarFuentes
        // se separan del flujo mediante el .block()

        serviceEstatica.enviarFuentes(rutasEstatica).subscribe();
        serviceProxy.enviarFuentes(rutasProxy).subscribe();
    }

    @Override
    public void cargarFuentes(List<RutaFuenteDTO> rutas){
        for(RutaFuenteDTO ruta: rutas){
            TipoFuente tipoFuente = obtenerTipoFuente(normalizadorStrings.normalizar(ruta.getTipo()));
            if(!fuenteRepository.existe(ruta.getRuta())){
                Fuente fuente = new Fuente(tipoFuente, ruta.getRuta());
                fuenteRepository.guardar(fuente);
            }
            this.enviarFuentes(rutas);
        }
    }

    @Override
    public void eliminarFuente(Long id){
        fuenteRepository.eliminar(id);
        hechoRepository.borrarHechosPorFuente(id);
        Fuente fuente = fuenteRepository.obtenerFuentePorId(id);
        if(fuente.getTipoFuente().equals(TipoFuente.ESTATICA))
            serviceEstatica.bajaFuente(fuente.getRuta()).subscribe();
        else if(fuente.getTipoFuente().equals(TipoFuente.PROXY))
            serviceProxy.bajaFuente(fuente.getRuta()).subscribe();
    }

    @Override
    public List<FuenteDTO> buscar(){
       List<Fuente> fuentes = fuenteRepository.buscarATodos();

       return fuentes.stream().map(this::fuenteToDTO).toList();
    }

    public FuenteDTO fuenteToDTO(Fuente fuente){
        FuenteDTO dto = new FuenteDTO();

        dto.setNombre(fuente.getNombre());
        dto.setId(fuente.getIdInterno());
        dto.setRuta(fuente.getRuta());
        return dto;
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

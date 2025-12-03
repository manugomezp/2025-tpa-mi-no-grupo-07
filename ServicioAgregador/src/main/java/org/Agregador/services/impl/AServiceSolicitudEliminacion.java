package org.Agregador.services.impl;

import org.Agregador.DetectorSpam.IDetectorDeSpam;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.Agregador.models.entities.SolicitudDeEliminacion.TipoEstado;
import org.Agregador.models.entities.Usuario.Administrador;
import org.Agregador.models.entities.Usuario.Usuario;
import org.Agregador.models.repository.IAdministradorRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.ISolicitudEliminacionRepository;
import org.Agregador.models.repository.IUsuarioRepository;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.logging.Logger;

@Service
public class AServiceSolicitudEliminacion implements IAServiceSolicitudEliminacion {

    private final AServiceDinamica aServiceDinamica;
    public ISolicitudEliminacionRepository solicitudEliminacionRepository;
    public IUsuarioRepository usuarioRepository;
    public IAdministradorRepository administradorRepository;
    public IHechoRepository hechoRepository;
    private final IDetectorDeSpam detectorDeSpam;
    private final AServiceEstatica aServiceEstatica;
    private final AServiceProxy aServiceProxy;

    public AServiceSolicitudEliminacion(ISolicitudEliminacionRepository solicitudEliminacionRepository, IUsuarioRepository usuarioRepository,
                                        IAdministradorRepository administradorRepository, IHechoRepository hechoRepository, IDetectorDeSpam detectorDeSpam, AServiceDinamica aServiceDinamica,
                                        AServiceEstatica aServiceEstatica, AServiceProxy aServiceProxy){
        this.hechoRepository = hechoRepository;
        this.usuarioRepository = usuarioRepository;
        this.detectorDeSpam = detectorDeSpam;
        this.solicitudEliminacionRepository = solicitudEliminacionRepository;
        this.administradorRepository = administradorRepository;
        this.aServiceDinamica = aServiceDinamica;
        this.aServiceEstatica = aServiceEstatica;
        this.aServiceProxy = aServiceProxy;
    }


    private static final Logger logger = Logger.getLogger(AServiceSolicitudEliminacion.class.getName());

    @Override
    public void recibirSolicitud(SolicitudInputDTO solicitudInputDTO){
        logger.info("Llego Solicitud a service");
        //VERIFICO SPAM. SI ES SPAM SE RECHAZA LA SOLICITUD (NO SE GUARDA)
        if (detectorDeSpam.esSpam(solicitudInputDTO.getDescripcion())) {
            logger.warning("Solicitud detectada como SPAM: '" + solicitudInputDTO.getDescripcion() + "'");
            return;
        }
        SolicitudDeEliminacion solicitud = new SolicitudDeEliminacion(solicitudInputDTO.getIdHecho(),
                solicitudInputDTO.getDescripcion(),solicitudInputDTO.getNombreUsuario());

        Administrador administrador;  ;
        if (administradorRepository.findAlAzar().isEmpty()) {
            administrador = new Administrador();
            Usuario usuario = new Usuario();
            usuario.setNombreUsuario("NoEncontroAdmin");
            usuario.setFechaDeIngreso(Date.from(Instant.now()));
            usuario.setRutaProfilePic("noPhoto");
            usuarioRepository.save(usuario);
            administrador.setUsuario(usuario);
            administrador.setNombreCompleto("NoEncontroAdmin");
            administradorRepository.save(administrador);
        }
        else {
            administrador = administradorRepository.findAlAzar().get();
        }
        solicitud.setAdminEncargado(administrador);
        solicitudEliminacionRepository.save(solicitud);
    }


    @Override
    public void aceptarSolicitud(Long id){
        //TODO ENVIAR MENSAJE A USUARIO QUE EFECTUO LA SOLICITUD???
        SolicitudDeEliminacion solicitudDeEliminacion = solicitudEliminacionRepository.findById(id).get();
        Hecho hecho = hechoRepository.findById(solicitudDeEliminacion.getHecho_id()).get();
        hecho.setEliminado(true);
        hecho.setFechaActualizacion(LocalDateTime.now());
        solicitudDeEliminacion.cambiarEstado(TipoEstado.ACEPTADO);

        eliminarHechoEnFuente(hecho);

        hechoRepository.save(hecho);
        solicitudEliminacionRepository.save(solicitudDeEliminacion);
    }

    public void eliminarHechoEnFuente(Hecho hecho){
        String ruta = hecho.getFuente().getNombre();
        TipoFuente tipo = hecho.getFuente().getTipoFuente();
        switch (tipo) {
            case ESTATICA -> aServiceEstatica.eliminarHecho(hecho.getIdExterno()).block();
            case PROXY -> aServiceProxy.eliminarHecho(hecho.getIdExterno()).block();
            case DINAMICA -> aServiceDinamica.eliminarHecho(hecho.getIdExterno()).block();
            default -> throw new UnsupportedOperationException("El tipo de fuente del hecho " + hecho.getId() + " no es valido");
        }

    }


    @Override
    public void rechazarSolicitud(Long id){
        //TODO ENVIAR MENSAJE A USUARIO QUE EFECTUO LA SOLICITUD???
        SolicitudDeEliminacion solicitudDeEliminacion = solicitudEliminacionRepository.findById(id).get();
        //solicitudDeEliminacion.cambiarEstado(TipoEstado.RECHAZADO);

        // LA CONSIGNA DICE QUE UNA VEZ RECHAZADA, SE ELIMINA POR COMPLETO.
        solicitudEliminacionRepository.deleteById(solicitudDeEliminacion.getId());
    }
}

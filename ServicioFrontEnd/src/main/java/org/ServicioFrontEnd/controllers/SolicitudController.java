package org.ServicioFrontEnd.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
// Se eliminó la importación de UsuarioDTO
import org.ServicioFrontEnd.dto.SolicitudEliminacionOutputDTO;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.security.access.prepost.PreAuthorize;
// Se eliminó la importación de Authentication
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import reactor.core.publisher.Mono;


@Controller
@RequestMapping("/solicitudes")
@RequiredArgsConstructor
public class SolicitudController {

    private final HechoService hechoService;
    // private final SolicitudService solicitudService;

    // --- Contribuyente ---

    /**
     * Muestra el formulario de solicitud de eliminación. Protegido por rol.
     * URL: /solicitudes/{idHecho}
     */
    @PreAuthorize("hasRole('CONTRIBUYENTE')")
    @GetMapping("/{idHecho}")
    public Mono<String> visualizarFormularioEliminacion(@PathVariable Long idHecho, Model model) {

        Mono<HechoDTO> hechoMono = hechoService.obtenerDetalleHecho(idHecho);

        return hechoMono.map(hecho -> {
            if (!model.containsAttribute("solicitudForm")) {
                model.addAttribute("solicitudForm", new SolicitudEliminacionOutputDTO());
            }

            model.addAttribute("hecho", hecho);

            // TODO setear usuario
            model.addAttribute("usuarioActual", null);

            return "contribuyentes/SolicitarEliminacion";
        }).onErrorReturn("error/404");
    }

    /**
     * Procesa el envío del formulario de solicitud de eliminación. Protegido por rol.
     * URL: /solicitudes/eliminacion/{id}
     */
    @PreAuthorize("hasRole('CONTRIBUYENTE')")
    @PostMapping("/eliminacion/{id}")
    public String procesarSolicitudEliminacion(
            @PathVariable("id") Long hechoId,
            @Valid @ModelAttribute("solicitudForm") SolicitudEliminacionOutputDTO solicitudForm,
            BindingResult result,
            RedirectAttributes redirectAttributes) { // Se eliminó Authentication del método

        // 1. Manejo de Errores de Validación (Size min 500, NotBlank)
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.solicitudForm", result);
            redirectAttributes.addFlashAttribute("solicitudForm", solicitudForm);

            return "redirect:/solicitudes/" + hechoId;
        }

        // 2. Procesar y Guardar la solicitud (Lógica de negocio)
        solicitudForm.setHechoId(hechoId);

        // TODO setear usuario
        String nombreUsuario = "USUARIO_PLACEHOLDER";

        try {
            // Ejemplo de llamada al servicio: TODO
            // solicitudService.guardarSolicitud(hechoId, solicitudForm.getDescripcion(), nombreUsuario);

            // 3. Éxito
            redirectAttributes.addFlashAttribute("mensajeExito", "Solicitud de eliminación enviada con éxito.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al procesar la solicitud: " + e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error interno al guardar la solicitud.");
        }

        // Redirigir al detalle del hecho
        return "redirect:/hechos/" + hechoId;
    }


    /// ADMIN
    // Mostrar Solicitudes
    // Mostrar 1 solicitud (Aceptar o rechazar solicitud de eliminaicon)
}
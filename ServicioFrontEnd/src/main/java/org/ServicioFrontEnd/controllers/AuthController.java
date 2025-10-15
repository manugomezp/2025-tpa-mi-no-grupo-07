package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.AuthResponseDTO;
import org.ServicioFrontEnd.dto.LoginInputDTO;
import org.ServicioFrontEnd.dto.RegistroInputDTO;
import org.ServicioFrontEnd.services.GestionUsuariosApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    GestionUsuariosApiService gestionUsuariosApiService;

    @GetMapping("/login")
    public String showLoginPage() {
        return "compartidas/InicioSesion"; // Return the login template (templates/compartidas/InicioSesion.html)
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "compartidas/Registrarse"; // Return the register template (templates/compartidas/Registrarse.html)
    }


    @PostMapping("/login")
    public String handleLogin(
            @ModelAttribute("loginRequest") LoginInputDTO loginRequest,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        log.info("Iniciando proceso de login para usuario: {}", loginRequest.getUsername());

        try {
            log.info("Llamando al servicio de login para usuario: {}", loginRequest.getUsername());
            // Llamar al servicio de login
            AuthResponseDTO response = gestionUsuariosApiService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );

            if (response == null) {
                log.warn("Login fallido para usuario: {}. Credenciales incorrectas", loginRequest.getUsername());
                model.addAttribute("error", "Usuario o contraseña incorrectos");
                return "compartidas/InicioSesion";
            }

            log.info("Login exitoso para usuario: {}. AccessToken: {}", loginRequest.getUsername(),
                    response.getAccessToken().substring(0, Math.min(20, response.getAccessToken().length())) + "...");

            // TODO: Guardar tokens en cookies

            log.info("Redirigiendo a PaginaPrincipal");
            // Redirigir a la página principal
            return "compartidas/PaginaPrincipal";
        } catch (RuntimeException e) {
            log.error("Error en el login para usuario: {}. Error: {}", loginRequest.getUsername(), e.getMessage(), e);
            model.addAttribute("error", e.getMessage());
            return "compartidas/InicioSesion";
        }
    }

    @PostMapping("/register")
    public String handleRegistro(
            @ModelAttribute("registroRequest") RegistroInputDTO registroRequest,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        log.info("Iniciando proceso de registro para usuario: {}", registroRequest.getUsername());

        try {
            // Validar que las contraseñas coincidan
            if (!registroRequest.getPassword().equals(registroRequest.getConfirmPassword())) {
                log.warn("Las contraseñas no coinciden para usuario: {}", registroRequest.getUsername());
                model.addAttribute("error", "Las contraseñas no coinciden");
                return "compartidas/Registrarse";
            }

            log.info("Llamando al servicio de registro para usuario: {}", registroRequest.getUsername());
            // Llamar al servicio de registro
            AuthResponseDTO response = gestionUsuariosApiService.registro(registroRequest);

            log.info("Registro exitoso para usuario: {}. AccessToken: {}", registroRequest.getUsername(),
                    response.getAccessToken().substring(0, Math.min(20, response.getAccessToken().length())) + "...");

            // TODO: Guardar tokens en cookies

            log.info("Redirigiendo a PaginaPrincipal");
            // Redirigir a la página principal
            return "compartidas/PaginaPrincipal";
        } catch (RuntimeException e) {
            log.error("Error en el registro para usuario: {}. Error: {}", registroRequest.getUsername(), e.getMessage(), e);
            model.addAttribute("error", e.getMessage());
            return "compartidas/Registrarse";
        }
    }
}

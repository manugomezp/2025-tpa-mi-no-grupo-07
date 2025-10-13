package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.LoginInputDTO;
import org.ServicioFrontEnd.services.GestionUsuariosApiService;
import org.ServicioFrontEnd.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class LoginController {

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


    @PostMapping("/send-login")
    public String handleLogin(
            @ModelAttribute("loginRequest") LoginInputDTO loginRequest,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        // Envía los datos de login al servicio de autenticación
        boolean loginExitoso = true; //webApiCallerService.login(usuario, contrasena);

        if (loginExitoso) {
            return "/compartidas/PaginaPrincipal"; // Redirige a la página principal si el login es exitoso
        } else {
            return "compartidas/InicioSesion"; // Vuelve a mostrar el login si falla
        }
    }
}

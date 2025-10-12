package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.services.internal.WebApiCallerService;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auth")
public class LoginController {

    private final WebApiCallerService webApiCallerService;

    public LoginController(WebApiCallerService webApiCallerService) {
        this.webApiCallerService = webApiCallerService;
    }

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
            @RequestParam("usuario") String usuario,
            @RequestParam("contrasena") String contrasena) {
        // Envía los datos de login al servicio de autenticación
        boolean loginExitoso = true; //webApiCallerService.login(usuario, contrasena);

        if (loginExitoso) {
            return "compartidas/NavegarColecciones"; // Redirige a la página principal si el login es exitoso
        } else {
            return "compartidas/InicioSesion"; // Vuelve a mostrar el login si falla
        }
    }
}

package org.ServicioFrontEnd.controllers;

import jakarta.servlet.http.HttpSession;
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
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import java.util.List;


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
            RedirectAttributes redirectAttributes,
            HttpServletRequest request,
            HttpServletResponse httpResponse) {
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

            request.getSession(true).setAttribute("ACCESS_TOKEN", response.getAccessToken());
            request.getSession(true).setAttribute("REFRESH_TOKEN", response.getRefreshToken());
            request.getSession(true).setAttribute("USERNAME", response.getUsername());
            request.getSession(true).setAttribute("ROLE", response.getRole());
            request.getSession(true).setAttribute("PERMISSIONS", response.getPermissions());

            request.getSession(true).setAttribute("LOGGED_IN", true);

            log.info("Login exitoso para usuario: {}. AccessToken: {}. Rol: {}. Permisos: {}", 
                    request.getSession().getAttribute("USERNAME"),
                    response.getAccessToken().substring(0, Math.min(20, response.getAccessToken().length())) + "...",
                    response.getRole(),
                    response.getPermissions()
                    );

            // Guardar tokens en cookies HttpOnly y en sesión
            if (response.getAccessToken() != null && !response.getAccessToken().isEmpty()) {
                Cookie accessCookie = new Cookie("accessToken", response.getAccessToken());
                accessCookie.setHttpOnly(true);
                accessCookie.setSecure(request.isSecure());
                accessCookie.setPath("/");
                accessCookie.setMaxAge(-1); // cookie de sesión
                httpResponse.addCookie(accessCookie);

                // Guardar también en sesión del servidor si es útil
                request.getSession(true).setAttribute("ACCESS_TOKEN", response.getAccessToken());
            }
            if (response.getRefreshToken() != null && !response.getRefreshToken().isEmpty()) {
                Cookie refreshCookie = new Cookie("refreshToken", response.getRefreshToken());
                refreshCookie.setHttpOnly(true);
                refreshCookie.setSecure(request.isSecure());
                refreshCookie.setPath("/");
                // Persistente 7 días (ajustar según políticas)
                refreshCookie.setMaxAge(7 * 24 * 60 * 60);
                httpResponse.addCookie(refreshCookie);
            }

            log.info("Redirigiendo a PaginaPrincipal");
            // Redirigir a la página principal
            // Crear Authentication para Spring Security
            List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + response.getRole()));

            // Crear un objeto de autenticación manual
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                response.getUsername(),
                null,
                authorities
            );

            // Registrar autenticación en el contexto de Spring Security
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            securityContext.setAuthentication(authentication);
            SecurityContextHolder.setContext(securityContext);

            // Guardar el contexto en la sesión HTTP (clave estándar de Spring Security)
            HttpSession session = request.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, securityContext);

            return "redirect:/PaginaPrincipal";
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
            RedirectAttributes redirectAttributes,
            HttpServletRequest request,
            HttpServletResponse httpResponse) {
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

            // Guardar tokens en cookies HttpOnly y en sesión
            if (response.getAccessToken() != null && !response.getAccessToken().isEmpty()) {
                Cookie accessCookie = new Cookie("accessToken", response.getAccessToken());
                accessCookie.setHttpOnly(true);
                accessCookie.setSecure(request.isSecure());
                accessCookie.setPath("/");
                accessCookie.setMaxAge(-1); // cookie de sesión
                httpResponse.addCookie(accessCookie);

                request.getSession(true).setAttribute("ACCESS_TOKEN", response.getAccessToken());
            }
            if (response.getRefreshToken() != null && !response.getRefreshToken().isEmpty()) {
                Cookie refreshCookie = new Cookie("refreshToken", response.getRefreshToken());
                refreshCookie.setHttpOnly(true);
                refreshCookie.setSecure(request.isSecure());
                refreshCookie.setPath("/");
                refreshCookie.setMaxAge(7 * 24 * 60 * 60);
                httpResponse.addCookie(refreshCookie);
            }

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

package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.dto.DomainDTO.PageResponse;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    private final HechoService hechoService;
    private static final int PAGE_SIZE = 40;

    @PutMapping
    public String editarHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        // TODO: Implementar llamada edición de hecho
        return null;
    }

    // Navegar hechos generales
    @GetMapping("/navegar-hechos")
    public Mono<String> navegarHechos(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String provincia,
            // 💡 Usamos fechaDelHecho para mapear directamente del frontend
            @RequestParam(required = false) String fechaDelHecho,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        final String cat = (categoria != null && categoria.isBlank()) ? null : categoria;
        final String prov = (provincia != null && provincia.isBlank()) ? null : provincia;

        // 1. Manejo y cálculo del rango de fecha
        String fechaDesde = null;
        String fechaHasta = null;

        if (fechaDelHecho != null && !fechaDelHecho.isBlank()) {
            fechaDesde = fechaDelHecho + "T00:00:00"; // Desde el inicio del día

            // Calculamos el final del día. Nota: asume que la fecha es yyyy-MM-dd
            try {
                LocalDate fechaSeleccionada = LocalDate.parse(fechaDelHecho);
                // El final del día es el día seleccionado a las 23:59:59.999...
                // Por convención, usamos T23:59:59 para el filtro del backend.
                fechaHasta = fechaDelHecho + "T23:59:59";
            } catch (Exception e) {
                // Manejar error de parseo si es necesario
                System.err.println("Error al parsear la fecha: " + fechaDelHecho);
            }
        }

        // 2. Llamada al servicio con ambos parámetros
        return hechoService.obtenerHechosPaginados(
                        cat,
                        null, null,
                        fechaDesde, // Usamos la fecha y hora calculada
                        fechaHasta, // Usamos la fecha y hora calculada
                        prov,
                        page, PAGE_SIZE)
                .map(pageResponse -> {
                    model.addAttribute("page", pageResponse);
                    model.addAttribute("paginaUrl", "/hechos/navegar-hechos");
                    model.addAttribute("categoria", cat);
                    model.addAttribute("provincia", prov);
                    model.addAttribute("fechaDelHecho", fechaDelHecho); // Pasamos el valor original al HTML
                    model.addAttribute("modoNav", null);
                    model.addAttribute("categoriasUnicas", hechoService.getCategoriasGuardadas());
                    model.addAttribute("provinciasUnicas", hechoService.getProvinciasGuardadas());
                    return "compartidas/NavegarHechos";
                });
    }

    @GetMapping("/coleccion/{coleccionId}")
    public Mono<String> navegarHechosColeccion(
            @PathVariable Long coleccionId,
            @RequestParam(defaultValue = "IRRESTRICTA") String modoNav,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String provincia,
            // 💡 Usamos fechaDelHecho
            @RequestParam(required = false) String fechaDelHecho,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        final String cat = (categoria != null && categoria.isBlank()) ? null : categoria;
        final String prov = (provincia != null && provincia.isBlank()) ? null : provincia;
        final String modo = (modoNav != null && modoNav.isBlank()) ? "IRRESTRICTA" : modoNav;

        // 1. Manejo y cálculo del rango de fecha (Igual que en el método anterior)
        String fechaDesde = null;
        String fechaHasta = null;

        if (fechaDelHecho != null && !fechaDelHecho.isBlank()) {
            fechaDesde = fechaDelHecho + "T00:00:00";
            try {
                LocalDate fechaSeleccionada = LocalDate.parse(fechaDelHecho);
                fechaHasta = fechaDelHecho + "T23:59:59";
            } catch (Exception e) {
                System.err.println("Error al parsear la fecha: " + fechaDelHecho);
            }
        }

        // 2. Llamada al servicio con ambos parámetros
        return hechoService.obtenerHechosDeColeccionPaginados(
                        coleccionId,
                        modo,
                        cat,
                        null, null,
                        fechaDesde,
                        fechaHasta,
                        prov,
                        page, PAGE_SIZE)
                .map(pageResponse -> {
                    model.addAttribute("page", pageResponse);
                    model.addAttribute("paginaUrl", "/hechos/coleccion/" + coleccionId);
                    model.addAttribute("coleccionId", coleccionId);
                    model.addAttribute("modoNav", modo);
                    model.addAttribute("categoria", cat);
                    model.addAttribute("provincia", prov);
                    model.addAttribute("fechaDelHecho", fechaDelHecho); // Pasamos el valor original al HTML
                    model.addAttribute("categoriasUnicas", hechoService.getCategoriasGuardadas());
                    model.addAttribute("provinciasUnicas", hechoService.getProvinciasGuardadas());
                    return "compartidas/NavegarHechos";
                });
    }

    // Ver hechos en mapa (todos)
    @GetMapping("/hechos-en-mapa")
    public String showHechosEnMapa(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechosMono = hechoService.obtenerHechos(
                categoria,
                null, null,
                fechaAcontecimientoDesde,
                fechaAcontecimientoHasta,
                null
        );

        List<HechoDTO> hechos = hechosMono.onErrorReturn(Collections.emptyList()).block();
        model.addAttribute("hechos", hechos);


        model.addAttribute("categorias", hechoService.getCategoriasGuardadas());
        model.addAttribute("provincias", hechoService.getProvinciasGuardadas());
        model.addAttribute("categoriasInfo", Map.of());

        return "compartidas/HechosEnMapa";
    }

    // Ver hechos de colección en mapa
    @GetMapping("/coleccion/{coleccionId}/mapa")
    public String showHechosColeccionMapa(
            @PathVariable Long coleccionId,
            @RequestParam(defaultValue = "IRRESTRICTA") String modoNav,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechosMono = hechoService.obtenerHechosDeColeccion(
                coleccionId,
                modoNav,
                categoria,
                null, null,
                fechaAcontecimientoDesde,
                fechaAcontecimientoHasta,
                null
        );

        List<HechoDTO> hechos = hechosMono.onErrorReturn(Collections.emptyList()).block();
        model.addAttribute("hechos", hechos);
        model.addAttribute("coleccionId", coleccionId);
        model.addAttribute("modoNav", modoNav);

        // ✅ Usar los conjuntos acumulados del servicio
        model.addAttribute("categorias", hechoService.getCategoriasGuardadas());
        model.addAttribute("provincias", hechoService.getProvinciasGuardadas());
        model.addAttribute("categoriasInfo", Map.of());

        return "compartidas/HechosEnMapa";
    }

    // Visualizar detalle de un hecho
    @GetMapping("/{idHecho}")
    public String visualizarDetalleHecho(@PathVariable Long idHecho, Model model) {
        Mono<HechoDTO> hechoMono = hechoService.obtenerDetalleHecho(idHecho);
        HechoDTO hecho = hechoMono.onErrorReturn(new HechoDTO()).block();
        model.addAttribute("hecho", hecho);
        return "compartidas/HechoDetallado";
    }

    // Formulario nuevo hecho
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("hechoDTO", new HechoDTO());
        model.addAttribute("titulo", "Subir Hecho - Meta Mapa");
        return "compartidas/SubirHecho";
    }

    @PostMapping
    public String crearHecho(@ModelAttribute HechoDTO hechoDTO,
                             RedirectAttributes redirectAttributes) {
        try {
            hechoService.crearHecho(hechoDTO).block();
            redirectAttributes.addFlashAttribute("success", "Hecho creado exitosamente");
            return "redirect:/hechos/navegar-hechos";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/hechos/nuevo";
        }
    }

    // Carga de fuentes CSV
    @GetMapping("/cargar-csv")
    public String mostrarFormularioCargaCSV() {
        return "admin/SubirFuenteEstatica";
    }

    @PostMapping("/cargar-csv")
    public String cargarCSV(@RequestParam("nombreFuente") String nombreFuente,
                            @RequestParam("archivoDataset") MultipartFile archivo,
                            RedirectAttributes redirectAttributes) {
        try {
            if (archivo.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Por favor selecciona un archivo");
                return "redirect:/hechos/cargar-csv";
            }

            String nombreArchivo = archivo.getOriginalFilename();
            if (nombreArchivo != null &&
                    !nombreArchivo.toLowerCase().endsWith(".csv") &&
                    !nombreArchivo.toLowerCase().endsWith(".xlsx") &&
                    !nombreArchivo.toLowerCase().endsWith(".json")) {
                redirectAttributes.addFlashAttribute("error",
                        "Formato de archivo no soportado. Use CSV, XLSX o JSON");
                return "redirect:/hechos/cargar-csv";
            }

            if (archivo.getSize() > 10 * 1024 * 1024) {
                redirectAttributes.addFlashAttribute("error",
                        "El archivo es demasiado grande. Máximo 10MB permitido");
                return "redirect:/hechos/cargar-csv";
            }

            List<Long> fuentesCreadas = hechoService.cargarFuenteCSV(nombreFuente, archivo).block();
            redirectAttributes.addFlashAttribute("success",
                    "Fuente cargada exitosamente. IDs creados: " + fuentesCreadas);
            return "redirect:/hechos/navegar-hechos";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Error al cargar la fuente: " + e.getMessage());
            return "redirect:/hechos/cargar-csv";
        }
    }





}
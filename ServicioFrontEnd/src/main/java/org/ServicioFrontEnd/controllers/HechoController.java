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

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;



@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    private final HechoService hechoService;
    private static final int PAGE_SIZE = 20;

    @PutMapping
    public String editarHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        // TODO: Implementar llamada edición de hecho
        return null;
    }

    @GetMapping("/navegar-hechos")
    public Mono<String> navegarHechos(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String provincia,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        return hechoService.obtenerHechos(categoria, null, null, null, null, provincia)
                .onErrorReturn(Collections.emptyList())
                .map(hechos -> {

                    int pageSize = 20;
                    int startIndex = page * pageSize;
                    int endIndex = Math.min(startIndex + pageSize, hechos.size());

                    List<HechoDTO> hechosPaginaActual = hechos.subList(startIndex, endIndex);
                    int totalPages = (int) Math.ceil((double) hechos.size() / pageSize);

                    Map<String, Object> pageMap = Map.of(
                            "content", hechosPaginaActual,
                            "number", page,
                            "size", pageSize,
                            "totalPages", totalPages,
                            "totalElements", (long) hechos.size(),
                            "hasPrevious", page > 0,
                            "hasNext", (page + 1) < totalPages
                    );

                    model.addAttribute("page", pageMap);
                    model.addAttribute("paginaUrl", "/hechos/navegar-hechos");
                    model.addAttribute("categoria", categoria);
                    model.addAttribute("provincia", provincia);

                    Set<String> categoriasUnicas = hechos.stream()
                            .map(HechoDTO::getCategoria)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toSet());

                    Set<String> provinciasUnicas = hechos.stream()
                            .map(HechoDTO::getProvincia)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toSet());

                    model.addAttribute("categoriasUnicas", categoriasUnicas);
                    model.addAttribute("provinciasUnicas", provinciasUnicas);

                    return "compartidas/NavegarHechos";
                });
    }

    @GetMapping("/coleccion/{coleccionId}")
    public Mono<String> navegarHechosColeccion(
            @PathVariable Long coleccionId,
            @RequestParam(defaultValue = "IRRESTRICTA") String modoNav,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String provincia,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        return hechoService.obtenerHechosDeColeccion(
                        coleccionId, modoNav, categoria, null, null, null, null, provincia)
                .onErrorReturn(Collections.emptyList())
                .map(hechos -> {

                    int pageSize = 20;
                    int startIndex = page * pageSize;
                    int endIndex = Math.min(startIndex + pageSize, hechos.size());

                    List<HechoDTO> hechosPaginaActual = hechos.subList(startIndex, endIndex);
                    int totalPages = (int) Math.ceil((double) hechos.size() / pageSize);

                    Map<String, Object> pageMap = Map.of(
                            "content", hechosPaginaActual,
                            "number", page,
                            "size", pageSize,
                            "totalPages", totalPages,
                            "totalElements", (long) hechos.size(),
                            "hasPrevious", page > 0,
                            "hasNext", (page + 1) < totalPages
                    );

                    model.addAttribute("page", pageMap);
                    model.addAttribute("paginaUrl", "/hechos/coleccion/" + coleccionId);
                    model.addAttribute("coleccionId", coleccionId);
                    model.addAttribute("modoNav", modoNav);
                    model.addAttribute("categoria", categoria);
                    model.addAttribute("provincia", provincia);

                    Set<String> categoriasUnicas = hechos.stream()
                            .map(HechoDTO::getCategoria)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toSet());

                    Set<String> provinciasUnicas = hechos.stream()
                            .map(HechoDTO::getProvincia)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toSet());

                    model.addAttribute("categoriasUnicas", categoriasUnicas);
                    model.addAttribute("provinciasUnicas", provinciasUnicas);

                    return "compartidas/NavegarHechos";
                });
    }

    // Ver hechos en mapa (todos) - Asegurando manejo de error
    @GetMapping("/hechos-en-mapa")
    public String showHechosEnMapa(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model){

        Mono<List<HechoDTO>> hechosMono = hechoService.obtenerHechos(
                categoria,
                null, null,
                fechaAcontecimientoDesde,
                fechaAcontecimientoHasta,
                null
        );
        // ✅ CORRECCIÓN: Manejo de error para devolver lista vacía en caso de fallo
        List<HechoDTO> hechos = hechosMono.onErrorReturn(Collections.emptyList()).block();
        model.addAttribute("hechos", hechos);

        Set<String> categoriasUnicas = hechos.stream()
                .map(HechoDTO::getCategoria)
                .filter(c -> c != null && !c.trim().isEmpty())
                .collect(Collectors.toSet());

        model.addAttribute("categorias", categoriasUnicas);
        model.addAttribute("categoriasInfo", Map.of());

        return "compartidas/HechosEnMapa";
    }

    // Ver hechos de colección en mapa - Asegurando manejo de error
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
        // ✅ CORRECCIÓN: Manejo de error para devolver lista vacía en caso de fallo
        List<HechoDTO> hechos = hechosMono.onErrorReturn(Collections.emptyList()).block();
        model.addAttribute("hechos", hechos);
        model.addAttribute("coleccionId", coleccionId);
        model.addAttribute("modoNav", modoNav);

        Set<String> categoriasUnicas = hechos.stream()
                .map(HechoDTO::getCategoria)
                .filter(c -> c != null && !c.trim().isEmpty())
                .collect(Collectors.toSet());

        model.addAttribute("categorias", categoriasUnicas);
        model.addAttribute("categoriasInfo", Map.of());

        return "compartidas/HechosEnMapa";
    }

    // Visualizar detalle de un hecho - Asegurando manejo de error
    @GetMapping("/{idHecho}")
    public String visualizarDetalleHecho(@PathVariable Long idHecho, Model model) {
        Mono<HechoDTO> hechoMono = hechoService.obtenerDetalleHecho(idHecho);
        // ✅ CORRECCIÓN: Devolver un DTO vacío en caso de error
        HechoDTO hecho = hechoMono.onErrorReturn(new HechoDTO()).block();
        model.addAttribute("hecho", hecho);
        return "compartidas/HechoDetallado";
    }

    // ... (Métodos crearHecho, cargarCSV, etc. sin cambios)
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


    @GetMapping("/cargar-csv")
    public String mostrarFormularioCargaCSV() {
        return "admin/SubirFuenteEstatica";
    }

    @PostMapping("/cargar-csv")
    public String cargarCSV(@RequestParam("nombreFuente") String nombreFuente,
                            @RequestParam("archivoDataset") MultipartFile archivo,
                            RedirectAttributes redirectAttributes) {
        try {
            // ... (Validaciones) ...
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
            // Llamar al servicio para procesar el archivo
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
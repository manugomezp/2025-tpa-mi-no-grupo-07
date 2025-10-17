package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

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

    @PutMapping
    public String editarHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        // TODO: Implementar llamada edición de hecho
        return null;
    }

    // Navegar hechos
    @GetMapping("/navegar-hechos")
    public String navegarHechos(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String provincia,
            //@RequestParam(required = false) Integer page,
            Model model) {

        List<HechoDTO> hechos = hechoService.obtenerHechos(
                categoria,
                fecha_reporte_desde,
                fecha_reporte_hasta,
                fecha_acontecimiento_desde,
                fecha_acontecimiento_hasta,
                provincia
                //,page
        ).block();
        System.out.println("Cantidad de hechos: " + Objects.requireNonNull(hechos).size());
        model.addAttribute("hechos", hechos);
        return "compartidas/NavegarHechos";
    }



    // Navegar hechos de una colección específica
    @GetMapping("/coleccion/{coleccionId}")
    public String navegarHechosColeccion(
            @PathVariable Long coleccionId,
            @RequestParam(defaultValue = "IRRESTRICTA") String modoNav, // CURADA o IRRESTRICTA
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String provincia,
            Model model) {

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechosDeColeccion(
                coleccionId,
                modoNav, // modoNavegacion: CURADA o IRRESTRICTA
                categoria,
                fecha_reporte_desde, // fechaReporteDesde
                fecha_reporte_hasta, // fechaReporteHasta
                fecha_acontecimiento_desde,
                fecha_acontecimiento_hasta,
                provincia
        );
        model.addAttribute("hechos", hechos.block());
        model.addAttribute("coleccionId", coleccionId);
        model.addAttribute("modoNav", modoNav);
        return "compartidas/NavegarHechos";
    }

//          EJEMPLO PAGINACION DE GEMINI
//         * Maneja la vista de hechos, ya sea globalmente o para una colección específica.
//         * Soporta paginación y filtrado.
//         */
//        @GetMapping({"/navegar-hechos", "/coleccion/{id}"})
//        public String navegarHechos(
//                @PathVariable(required = false) Long id, // coleccionId
//                @RequestParam(required = false) String modoNav,
//                @RequestParam(required = false) String categoria,
//                @RequestParam(required = false) String fechaAcontecimientoDesde,
//                Pageable pageable, // Manejo automático de page, size y sort
//                Model model) {
//
//            // 1. Determinar la URL base para la paginación (clave para Thymeleaf)
//            String paginaUrl;
//            if (id != null) {
//                paginaUrl = "/hechos/coleccion/" + id;
//            } else {
//                paginaUrl = "/hechos/navegar-hechos";
//            }
//
//            // 2. Obtener los hechos paginados (Asumo que retorna un Page<HechoDTO>)
//            Page<HechoDTO> hechosPage = hechoService.buscarHechos(id, modoNav, categoria, fechaAcontecimientoDesde, pageable);
//
//            // 3. Agregar los datos al modelo
//            model.addAttribute("page", hechosPage); // El objeto Page<HechoDTO>
//            model.addAttribute("hechos", hechosPage.getContent()); // Solo la lista (aunque ya está en page)
//            model.addAttribute("paginaUrl", paginaUrl); // URL base para construir enlaces de paginación
//
//            // Mantener filtros y estado de navegación
//            model.addAttribute("coleccionId", id);
//            model.addAttribute("modoNav", modoNav);
//            model.addAttribute("categoria", categoria);
//            model.addAttribute("fechaDelHecho", fechaAcontecimientoDesde); // Uso este nombre para simplificar la URL
//            // ... añadir categoriasUnicas y provinciasUnicas
//
//            return "hechos/listado";
//        }


    // Ver hechos en mapa (todos)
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
        List<HechoDTO> hechos = hechosMono.block();
        model.addAttribute("hechos", hechos);

        // 💡 FIX 1: Extraer categorías únicas de los hechos
        Set<String> categoriasUnicas = hechos.stream()
                .map(HechoDTO::getCategoria)
                .filter(c -> c != null && !c.trim().isEmpty())
                .collect(Collectors.toSet());

        model.addAttribute("categorias", categoriasUnicas); // Lista para el SELECT
        model.addAttribute("categoriasInfo", Map.of()); // Se pasa vacío para evitar errores de inyección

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
        List<HechoDTO> hechos = hechosMono.block();
        model.addAttribute("hechos", hechos);
        model.addAttribute("coleccionId", coleccionId);
        model.addAttribute("modoNav", modoNav);

        // 💡 FIX 2: Extraer categorías únicas de los hechos
        Set<String> categoriasUnicas = hechos.stream()
                .map(HechoDTO::getCategoria)
                .filter(c -> c != null && !c.trim().isEmpty())
                .collect(Collectors.toSet());

        model.addAttribute("categorias", categoriasUnicas); // Lista para el SELECT
        model.addAttribute("categoriasInfo", Map.of()); // Se pasa vacío para evitar errores de inyección

        return "compartidas/HechosEnMapa";
    }



    // Visualizar detalle de un hecho
    @GetMapping("/{idHecho}")
    public String visualizarDetalleHecho(@PathVariable Long idHecho, Model model) {
        Mono<HechoDTO> hechoMono = hechoService.obtenerDetalleHecho(idHecho);
        HechoDTO hecho = hechoMono.block();
        model.addAttribute("hecho", hecho);
        return "compartidas/HechoDetallado";
    }




    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("hechoDTO", new HechoDTO());
        model.addAttribute("titulo", "Subir Hecho - Meta Mapa");
        return "compartidas/SubirHecho";
    }

    @PostMapping
    // @PreAuthorize("hasAnyRole('CONTRIBUYENTE')") los hechos los pueden subir tmb visualizadores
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


    // Mostrar formulario para carga CSV
    @GetMapping("/cargar-csv")
  //  @PreAuthorize("hasRole('ADMIN')")
    public String mostrarFormularioCargaCSV() {
        return "admin/SubirFuenteEstatica";
    }

    // Procesar carga de CSV
    @PostMapping("/cargar-csv")
    //@PreAuthorize("hasRole('ADMIN')")
    public String cargarCSV(@RequestParam("nombreFuente") String nombreFuente,
                            @RequestParam("archivoDataset") MultipartFile archivo,
                            RedirectAttributes redirectAttributes) {
        try {
            // Validar que el archivo no esté vacío
            if (archivo.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Por favor selecciona un archivo");
                return "redirect:/hechos/cargar-csv";
            }

            // Validar tipo de archivo
            String nombreArchivo = archivo.getOriginalFilename();
            if (nombreArchivo != null &&
                    !nombreArchivo.toLowerCase().endsWith(".csv") &&
                    !nombreArchivo.toLowerCase().endsWith(".xlsx") &&
                    !nombreArchivo.toLowerCase().endsWith(".json")) {
                redirectAttributes.addFlashAttribute("error",
                        "Formato de archivo no soportado. Use CSV, XLSX o JSON");
                return "redirect:/hechos/cargar-csv";
            }

            // Validar tamaño del archivo (10MB máximo)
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
    /// ADMIN
    // Mostrar Solicitudes
    // Mostrar 1 solicitud (Formulario para poder rechazar, aceptar o aceptar con cambios)
    // Post Ese form
}
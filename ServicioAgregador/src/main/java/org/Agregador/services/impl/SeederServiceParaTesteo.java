package org.Agregador.services.impl;

import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioCategoria;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioCompuesto;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioFecha;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioPertenencia;
import org.Agregador.models.repository.*;
import org.Agregador.services.ISeederParaTesteo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SeederServiceParaTesteo implements ISeederParaTesteo, CommandLineRunner {
    @Autowired
    private IColeccionesRepository coleccionesRepository;
    @Autowired
    private IFuenteRepository fuenteRepository;
    @Autowired
    private IHechoRepository hechoRepository;
    @Autowired
    private ICriterioDePertenenciaRepository criterioDePertenenciaRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;
    @org.springframework.beans.factory.annotation.Value("${app.seeder.limpiar_bd}")
    private boolean limpiar_bd;

    @Override
    public void init() {

        if (limpiar_bd) {
            System.out.println(">>> SEEDER: Limpiando base de datos...");

            coleccionesRepository.deleteAll();
            hechoRepository.deleteAll();
            fuenteRepository.deleteAll();
            criterioDePertenenciaRepository.deleteAll();
            categoriaRepository.deleteAll();
            System.out.println(">>> SEEDER: Base de datos limpiada");
        }

        Fuente fuente = new Fuente(TipoFuente.ESTATICA, "../ServicioEstatico/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv");
        // COL1\
        LocalDateTime fecha_inicial = LocalDateTime.parse("2007-01-01T00:00:00");
        LocalDateTime fecha_final = LocalDateTime.parse("2007-12-31T23:59:59");
        CriterioFecha criterioFecha = new CriterioFecha(fecha_inicial, fecha_final);

        Coleccion coleccionUno = new Coleccion("Hechos- 2007", "Contiene todo tipo de hechos ocurridos en 2007 a nivel nacional", criterioFecha);
        coleccionUno.agregarFuente(fuente);
        // COL2
        Categoria rafagas =  new Categoria("RAFAGAS DE MAS DE 100 KM/H");
        categoriaRepository.save(rafagas);
        System.out.println("EL ID DE LA CATEGORÍA ES: " + rafagas.getId());

        CriterioCategoria criterioCategoria = new CriterioCategoria(rafagas);
        Coleccion coleccionDos = new Coleccion("RAFAGAS", "Contiene hechos historicos catalogados bajo la categoria 'RAFAGAS...'", criterioCategoria);
        coleccionDos.agregarFuente(fuente);
        // OTRAS COL LUEGO...
        Coleccion coleccionTres = new Coleccion("RAFAGAS 2", "Contiene hechos historicos catalogados bajo la categoria 'RAFAGAS...'", criterioCategoria);
        // Como no se agregó la fuente esta colección debería terminar vacía
        // OTRAS COL LUEGO..
        CriterioCompuesto criterioCompuesto = new CriterioCompuesto();
        criterioCompuesto.addCriterio(criterioCategoria);
        criterioCompuesto.addCriterio(criterioFecha);
        Coleccion coleccionCuatro = new Coleccion("Rafagas en 2007.", "Contiene Vendavales ocurridos en el anio 2010", criterioCompuesto);
        coleccionCuatro.agregarFuente(fuente);

        criterioDePertenenciaRepository.saveAll(List.of(criterioCategoria, criterioFecha, criterioCompuesto));
        coleccionesRepository.saveAll(List.of(coleccionUno, coleccionDos, coleccionTres, coleccionCuatro));
    }

    @Override
    public void run(String... args) throws Exception {
        this.init();
    }
}

package org.Agregador.services.impl;

import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioCategoria;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioCompuesto;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioFecha;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioPertenencia;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.ICriterioDePertenenciaRepository;
import org.Agregador.models.repository.IFuenteRepository;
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
    private ICriterioDePertenenciaRepository criterioDePertenenciaRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Override
    public void init() {

        Fuente fuente = new Fuente(TipoFuente.ESTATICA, "https://drive.google.com/drive/u/0/folders/1m20Jt-AEGuVRlok3-eO26c84fm3C2Hau");
        fuenteRepository.save(fuente);
        // COL1
        LocalDateTime fecha_inicial = LocalDateTime.parse("2024-01-01T00:00:00");
        LocalDateTime fecha_final = LocalDateTime.parse("2024-12-31T23:59:59");
        CriterioFecha criterioFecha = new CriterioFecha(fecha_inicial, fecha_final);

        Coleccion coleccionUno = new Coleccion("Hechos- 2024", "Contiene todo tipo de hechos ocurridos en 2024 a nivel nacional", criterioFecha);
       coleccionUno.agregarFuente(fuente);
        // COL2
        Categoria desastreNatural =  new Categoria("Desastre Natural");
        categoriaRepository.save(desastreNatural);
        System.out.println("EL ID DE LA CATEGORÍA ES: " + desastreNatural.getId());

        CriterioCategoria criterioCategoria = new CriterioCategoria(desastreNatural);
        Coleccion coleccionDos = new Coleccion("Desastres Naturales", "Contiene hechos historicos catalogados bajo la categoria 'Desastre Natural'", criterioCategoria);
        coleccionDos.agregarFuente(fuente);
        // OTRAS COL LUEGO...
        Coleccion coleccionTres = new Coleccion("Desastres Naturales 2", "Contiene hechos historicos catalogados bajo la categoria 'Desastre Natural'", criterioCategoria);
        // Como no se agregó la fuente esta colección debería terminar vacía
        // OTRAS COL LUEGO..
        CriterioCompuesto criterioCompuesto = new CriterioCompuesto();
        criterioCompuesto.addCriterio(criterioCategoria);
        criterioCompuesto.addCriterio(criterioFecha);
        Coleccion coleccionCuatro = new Coleccion("Desastres Naturales en 2024.", "Contiene desastres naturales ocurridos en el anio 2010", criterioCompuesto);


        criterioDePertenenciaRepository.save(criterioCategoria);
        criterioDePertenenciaRepository.save(criterioFecha);
        criterioDePertenenciaRepository.save(criterioCompuesto);
        coleccionesRepository.save(coleccionUno);
        coleccionesRepository.save(coleccionDos);
        coleccionesRepository.save(coleccionTres);
        coleccionesRepository.save(coleccionCuatro);
    }

    @Override
    public void run(String... args) throws Exception {
        this.init();
    }
}

package __tpa_mi_no_grupo_07.services.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.models.repository.IFuenteRepository;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.services.ISeederParaTesteo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;


@Service
public class SeederParaTesteo implements ISeederParaTesteo, CommandLineRunner {
    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;


    @Override
    public void init() {

        Fuente fuente =  new Fuente("Fuente Uno", "Ruta Uno");
        Fuente fuenteDos = new Fuente("Fuente Dos", "Ruta Dos");
        Fuente fuenteTres = new Fuente("Fuente Tres", "Ruta Tres");



        fuenteRepository.guardar(fuente);
        fuenteRepository.guardar(fuenteDos);
        fuenteRepository.guardar(fuenteTres);

        Hecho unHecho = new Hecho("unHecho", "Una Descripcion", fuente);
        Hecho hechoDos = new Hecho("hechoDos", "Una Descripcion", fuente);
        Hecho hechoTres = new Hecho("hechoTres", "Una Descripcion", fuente);
        Hecho hechoCuatro = new Hecho("hechoCuatro", "Una Descripcion",  fuenteDos);
        Hecho hechoCinco = new Hecho("hechoCinco", "Una Descripcion",  fuenteDos);
        Hecho hechoSeis = new Hecho("hechoSeis", "Una Descripcion", fuenteTres);
        Hecho hechoSiete = new Hecho("hechoSiete", "Una Descripcion", fuenteTres);
        Hecho hechoOcho = new Hecho("hechoOcho", "Una Descripcion", fuenteTres);

        hechoRepository.guardar(unHecho);
        hechoRepository.guardar(hechoDos);
        hechoRepository.guardar(hechoTres);
        hechoRepository.guardar(hechoCuatro);
        hechoRepository.guardar(hechoCinco);
        hechoRepository.guardar(hechoSeis);
        hechoRepository.guardar(hechoSiete);
        hechoRepository.guardar(hechoOcho);
    }

    @Override
    public void run(String... args) throws Exception {
        this.init();
    }
}

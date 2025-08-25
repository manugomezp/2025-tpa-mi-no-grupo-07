package __tpa_mi_no_grupo_07.services.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.models.repository.IFuenteRepository;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.services.IFuenteService;
import __tpa_mi_no_grupo_07.services.ISeederParaTesteo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;


@Service
public class SeederParaTesteo implements ISeederParaTesteo, CommandLineRunner {
    @Autowired
    private IHechoRepository hechoRepository;

    // @Autowired
    // private IFuenteRepository fuenteRepository;

    @Autowired
        IFuenteService fuenteService;

    @Override
    public void init() {
        
        fuenteService.cargarFuente("Fuente Seeder","ServicioEstatico/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv");

        
    }

    @Override
    public void run(String... args) throws Exception {
        this.init();
    }
}

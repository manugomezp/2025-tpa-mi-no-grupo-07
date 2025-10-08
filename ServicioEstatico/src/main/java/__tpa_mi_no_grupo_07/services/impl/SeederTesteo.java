package __tpa_mi_no_grupo_07.services.impl;

import __tpa_mi_no_grupo_07.models.entities.Fuentes.AdapterImportadorCSV;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.models.repository.IFuenteRepository;
import __tpa_mi_no_grupo_07.services.IFuenteService;
import __tpa_mi_no_grupo_07.services.ISeederTesteo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class SeederTesteo implements ISeederTesteo,CommandLineRunner {
    @Autowired
    IFuenteService fuenteService;
    @Autowired
    IFuenteRepository fuenteRepository;

    AdapterImportadorCSV adapterImportadorCSV = new AdapterImportadorCSV();

    @Override
    public void init() {

        String ruta = "C:\\Users\\manuy\\2025-tpa-mi-no-grupo-07\\ServicioEstatico\\ArchivosFuentesEstaticas\\desastres_naturales_argentina.csv";
        fuenteService.cargarFuente("Desastres Naturales- CSV", ruta );
        Fuente desastresNaturalesCSV = fuenteRepository.findFuenteByRuta(ruta);
        System.out.println("EL ID DE ESTA FUENTE ES: " +  desastresNaturalesCSV.getId());
        adapterImportadorCSV.importarFuente(desastresNaturalesCSV);
    }

    @Override
    public void run(String... args) throws Exception {

        this.init();
    }
}

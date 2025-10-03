package org.ServicioDinamico.services.impl;


import org.ServicioDinamico.models.entities.Hechos.Hecho;
import org.ServicioDinamico.models.repository.IHechoRepository;
import org.ServicioDinamico.services.ISeederParaTesteo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;


@Service
public class SeederParaTesteo implements ISeederParaTesteo, CommandLineRunner {
    @Autowired
    private IHechoRepository hechoRepository;

    @Override
    public void init() {

        //TODO USAR UN CONSTRUCTOR Q NO REVIENTE CON JPA!!!!
//        Hecho unHecho = new Hecho("unHecho", "Una Descripcion");
//        Hecho hechoDos = new Hecho("hechoDos", "Una Descripcion");
//        Hecho hechoTres = new Hecho("hechoTres", "Una Descripcion");
//        Hecho hechoCuatro = new Hecho("hechoCuatro", "Una Descripcion");
//        Hecho hechoCinco = new Hecho("hechoCinco", "Una Descripcion");
//        Hecho hechoSeis = new Hecho("hechoSeis", "Una Descripcion");
//        Hecho hechoSiete = new Hecho("hechoSiete", "Una Descripcion");
//        Hecho hechoOcho = new Hecho("hechoOcho", "Una Descripcion");
//
//        hechoRepository.save(unHecho);
//        hechoRepository.save(hechoDos);
//        hechoRepository.save(hechoTres);
//        hechoRepository.save(hechoCuatro);
//        hechoRepository.save(hechoCinco);
//        hechoRepository.save(hechoSeis);
//        hechoRepository.save(hechoSiete);
//        hechoRepository.save(hechoOcho);
//
//        System.out.println(">>> : ESTUVE EN EL SEEDER " + hechoRepository.buscarATodos().size());
//        System.out.println(">>> ID HECHO X OUTPUT DTO EN SEEDER " + hechoRepository.buscarATodos().get(0).getId());

    }

    @Override
    public void run(String... args) throws Exception {
        this.init();
    }
}

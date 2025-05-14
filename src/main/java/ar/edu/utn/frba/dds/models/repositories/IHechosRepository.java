package ar.edu.utn.frba.dds.models.repositories;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;

import java.util.List;


public interface IHechosRepository {


   // public Hecho buscarPor(Long id);
    public void guardar(Hecho hecho);
    public void borrar(Hecho hecho);
    //public List<Hecho> buscarATodos();
}

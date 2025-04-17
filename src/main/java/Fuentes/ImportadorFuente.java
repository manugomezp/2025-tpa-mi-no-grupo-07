package Fuentes;

import Coleccion.Hecho;
import Coleccion.Ubicacion;
import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static Coleccion.TipoOrigen.CARGA_DATASET;

public interface ImportadorFuente {

    public List<Hecho> importar(Fuente fuente);
}
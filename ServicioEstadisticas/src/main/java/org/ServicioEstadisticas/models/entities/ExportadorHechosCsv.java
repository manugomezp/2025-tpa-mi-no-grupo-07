package org.ServicioEstadisticas.models.entities;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExportadorHechosCsv {

    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public String escribir(List<Hecho> hechos) {
        StringBuilder sb = new StringBuilder();

        sb.append("id,coleccion,provincia_id,provincia_nombre,categoria,fecha_del_hecho\n");

        for (Hecho h : hechos) {
            String id = safe(h.getId());
            String coleccion = safe(h.getColeccion());
            String provId = h.getProvincia() != null ? safe(h.getProvincia().getId()) : "";
            String provNombre = h.getProvincia() != null ? safe(h.getProvincia().getNombre()) : "";
            String categoria = safe(h.getCategoria());
            String fecha = h.getFechaDelHecho() != null ? quote(h.getFechaDelHecho().format(TS_FMT)) : "";

            sb.append(id).append(",")
                    .append(coleccion).append(",")
                    .append(provId).append(",")
                    .append(provNombre).append(",")
                    .append(categoria).append(",")
                    .append(fecha).append("\n");
        }
        return sb.toString();
    }
    private String safe(Object value) {
        if (value == null) return "";
        return quote(value.toString());
    }
    private String quote(String s) {
        boolean mustQuote = s.contains(",") || s.contains("\"") || s.contains("\n") || s.contains("\r");
        if (!mustQuote) return s;
        String escaped = s.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }
}

package org.Agregador.models.dtos.output;

import lombok.Data;

import java.util.List;

@Data
public class PageResponse<HechoOutputDTO> {
    private List<HechoOutputDTO> content; // Los hechos que va a mostrar
    private Integer page; // la página a la que pertenecen esos hechos
    private Integer size; // el tamaño de la página o cuantos hechos entran ahí
    private Long totalElements; // cantidad total de elementos en todas las páginas
    private Integer totalPages; // cantidad total de páginas

    public PageResponse(List<HechoOutputDTO> content, Integer page, Integer size, Long totalElements) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = (int) Math.ceil((double) totalElements / size);
    }

}



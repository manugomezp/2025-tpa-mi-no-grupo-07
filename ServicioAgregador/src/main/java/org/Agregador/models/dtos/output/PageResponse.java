package org.Agregador.models.dtos.output;

import lombok.Data;

import java.util.List;

@Data
public class PageResponse<HechoOutputDTO> {
    private List<HechoOutputDTO> content;
    private Integer page;
    private Integer size;
    private Long totalElements;
    private Integer totalPages;

    public PageResponse(List<HechoOutputDTO> content, Integer page, Integer size, Long totalElements) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = (int) Math.ceil((double) totalElements / size);
    }

}



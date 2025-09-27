package br.ifsp.contacts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.Page;
import java.util.List;

@Schema(description = "DTO para resposta paginada")
public class PageResponseDTO<T> {
    
    @Schema(description = "Lista de elementos da página atual")
    private List<T> content;
    
    @Schema(description = "Número da página atual (baseado em 0)", example = "0")
    private int page;
    
    @Schema(description = "Tamanho da página", example = "10")
    private int size;
    
    @Schema(description = "Total de elementos em todas as páginas", example = "25")
    private long totalElements;
    
    @Schema(description = "Total de páginas", example = "3")
    private int totalPages;
    
    @Schema(description = "Indica se é a primeira página", example = "true")
    private boolean first;
    
    @Schema(description = "Indica se é a última página", example = "false")
    private boolean last;
    
    @Schema(description = "Indica se há próxima página", example = "true")
    private boolean hasNext;
    
    @Schema(description = "Indica se há página anterior", example = "false")
    private boolean hasPrevious;

    public PageResponseDTO() {}

    public PageResponseDTO(Page<T> page) {
        this.content = page.getContent();
        this.page = page.getNumber();
        this.size = page.getSize();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        this.first = page.isFirst();
        this.last = page.isLast();
        this.hasNext = page.hasNext();
        this.hasPrevious = page.hasPrevious();
    }

    // Getters e Setters
    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }

    public boolean isHasPrevious() {
        return hasPrevious;
    }

    public void setHasPrevious(boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
    }
}

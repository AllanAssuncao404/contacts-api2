package br.ifsp.contacts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO para representar um endereço")
public class AddressDTO {
    
    @Schema(description = "ID único do endereço", example = "1")
    private Long id;
    
    @Schema(description = "Nome da rua", example = "Rua das Flores")
    @NotBlank(message = "A rua não pode estar vazia")
    private String rua;
    
    @Schema(description = "Nome da cidade", example = "São Paulo")
    @NotBlank(message = "A cidade não pode estar vazia")
    private String cidade;
    
    @Schema(description = "Sigla do estado (2 letras maiúsculas)", example = "SP")
    @NotBlank(message = "O estado não pode estar vazio")
    @Size(min = 2, max = 2, message = "O estado deve ter exatamente 2 caracteres (sigla)")
    @Pattern(regexp = "[A-Z]{2}", message = "O estado deve ser representado por duas letras maiúsculas")
    private String estado;
    
    @Schema(description = "CEP no formato 99999-999", example = "12345-678")
    @NotBlank(message = "O CEP não pode estar vazio")
    @Pattern(regexp = "\\d{5}-\\d{3}", message = "O CEP deve estar no formato 99999-999")
    private String cep;
    
    @Schema(description = "ID do contato proprietário do endereço", example = "1")
    private Long contactId;

    // Construtores
    public AddressDTO() {}

    public AddressDTO(String rua, String cidade, String estado, String cep) {
        this.rua = rua;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public Long getContactId() {
        return contactId;
    }

    public void setContactId(Long contactId) {
        this.contactId = contactId;
    }
}

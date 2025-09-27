package br.ifsp.contacts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.ArrayList;

@Schema(description = "DTO para representar um contato")
public class ContactDTO {
    
    @Schema(description = "ID único do contato", example = "1")
    private Long id;
    
    @Schema(description = "Nome completo do contato", example = "João Silva")
    @NotBlank(message = "O nome não pode estar vazio")
    private String nome;
    
    @Schema(description = "Endereço de email do contato", example = "joao.silva@email.com")
    @NotBlank(message = "O email não pode estar vazio")
    @Email(message = "Formato de email inválido")
    private String email;
    
    @Schema(description = "Número de telefone do contato", example = "11999999999")
    @NotBlank(message = "O telefone não pode estar vazio")
    @Size(min = 8, max = 15, message = "O telefone deve ter entre 8 e 15 caracteres")
    @Pattern(regexp = "\\d+", message = "O telefone deve conter apenas números")
    private String telefone;

    @Schema(description = "Lista de endereços do contato")
    @NotEmpty(message = "O contato deve ter pelo menos um endereço")
    private List<AddressDTO> addresses = new ArrayList<>();

    // Construtores
    public ContactDTO() {}

    public ContactDTO(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<AddressDTO> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<AddressDTO> addresses) {
        this.addresses = addresses;
    }
}

package br.ifsp.contacts.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;

import br.ifsp.contacts.dto.ContactDTO;
import br.ifsp.contacts.dto.AddressDTO;
import br.ifsp.contacts.dto.PageResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import br.ifsp.contacts.exception.ResourceNotFoundException;
import br.ifsp.contacts.model.Address;
import br.ifsp.contacts.model.Contact;
import br.ifsp.contacts.repository.ContactRepository;
import br.ifsp.contacts.service.ContactService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/contacts")
@Tag(name = "Contatos", description = "API para gerenciamento de contatos")
public class ContactController {
    
    @Autowired
    private ContactRepository contactRepository;
    
    @Autowired
    private ContactService contactService;

    @Operation(summary = "Listar todos os contatos", description = "Retorna uma lista paginada de todos os contatos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contatos retornada com sucesso")
    })
    @GetMapping    
    public PageResponseDTO<ContactDTO> getAllContacts(
            @Parameter(description = "Parâmetros de paginação e ordenação")
            @PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<Contact> contactPage = contactRepository.findAll(pageable);
        return new PageResponseDTO<>(contactPage.map(contactService::toDTO));
    }

    /**
     * Busca contatos pelo nome usando query parameter
     * Exemplo: GET /api/contacts/search?name=João
     * @param name Nome ou parte do nome a ser buscado
     * @return Lista de contatos que correspondem ao critério
     */
    @GetMapping("/search")
    public List<ContactDTO> searchContactsByName(@RequestParam("name") String name) {
        return contactService.toDTOList(contactRepository.findByNomeContainingIgnoreCase(name));
    }
    
    /**
     * Busca contatos pelo nome usando query parameter com paginação
     * Exemplo: GET /api/contacts/search-paginated?name=João&page=0&size=5&sort=nome,asc
     * @param name Nome ou parte do nome a ser buscado
     * @param pageable Informações de paginação e ordenação
     * @return Página de contatos que correspondem ao critério
     */
    @GetMapping("/search-paginated")
    public PageResponseDTO<ContactDTO> searchContactsByNamePaginated(
            @RequestParam("name") String name,
            @PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<Contact> contactPage = contactRepository.findByNomeContainingIgnoreCase(name, pageable);
        return new PageResponseDTO<>(contactPage.map(contactService::toDTO));
    }

    @Operation(summary = "Buscar contato por ID", description = "Retorna um contato específico pelo seu ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contato encontrado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    @GetMapping("{id}")
    public ContactDTO getContactById(
            @Parameter(description = "ID do contato", example = "1")
            @PathVariable Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));
        return contactService.toDTO(contact);
    }

    @Operation(summary = "Criar novo contato", description = "Cria um novo contato com endereços")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Contato criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContactDTO createContact(@Valid @RequestBody ContactDTO contactDTO) {
        Contact contact = contactService.toEntity(contactDTO);
        Contact savedContact = contactRepository.save(contact);
        return contactService.toDTO(savedContact);
    }
    
    @PutMapping("/{id}")
    public ContactDTO updateContact(@PathVariable Long id, @Valid @RequestBody ContactDTO updatedContactDTO) {
        Contact existingContact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));
        
        Contact updatedContact = contactService.toEntity(updatedContactDTO);
        existingContact.setNome(updatedContact.getNome());
        existingContact.setEmail(updatedContact.getEmail());
        existingContact.setTelefone(updatedContact.getTelefone());
        existingContact.setAddresses(updatedContact.getAddresses());

        Contact savedContact = contactRepository.save(existingContact);
        return contactService.toDTO(savedContact);
    }

    /**
     * Atualiza parcialmente um contato existente (PATCH)
     * Apenas os campos enviados na requisição serão atualizados
     * Exemplo: PATCH /api/contacts/1 com body: {"email": "novoemail@email.com"}
     * @param id ID do contato a ser atualizado
     * @param updates Map com os campos a serem atualizados
     * @return Contato atualizado ou erro 404 se não encontrado
     */
    @PatchMapping("/{id}")
    public ContactDTO updateContactPartial(@PathVariable Long id, @RequestBody Map<String, String> updates) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));

        updates.forEach((key, value) -> {
            switch (key) {
                case "nome":
                    contact.setNome(value);
                    break;
                case "telefone":
                    contact.setTelefone(value);
                    break;
                case "email":
                    contact.setEmail(value);
                    break;
            }
        });

        Contact savedContact = contactRepository.save(contact);
        return contactService.toDTO(savedContact);
    }

    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        contactRepository.deleteById(id);
    }

    /**
     * Obtém todos os endereços de um contato específico
     * Exemplo: GET /api/contacts/1/addresses
     * @param id ID do contato
     * @return Lista de endereços do contato
     */
    @GetMapping("/{id}/addresses")
    public List<AddressDTO> getContactAddresses(@PathVariable Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));
        return contactService.addressToDTOList(contact.getAddresses());
    }

}

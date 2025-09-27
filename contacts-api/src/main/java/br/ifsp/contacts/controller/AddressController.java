package br.ifsp.contacts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;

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
import br.ifsp.contacts.repository.AddressRepository;
import br.ifsp.contacts.repository.ContactRepository;
import br.ifsp.contacts.service.ContactService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/addresses")
@Tag(name = "Endereços", description = "API para gerenciamento de endereços")
public class AddressController {
    
    @Autowired
    private AddressRepository addressRepository;
    
    @Autowired
    private ContactRepository contactRepository;
    
    @Autowired
    private ContactService contactService;

    @Operation(summary = "Listar endereços de um contato", description = "Retorna todos os endereços de um contato específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de endereços retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    @GetMapping("/contacts/{contactId}")
    public List<AddressDTO> getAddressesByContact(
            @Parameter(description = "ID do contato", example = "1")
            @PathVariable Long contactId) {
        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + contactId));
        
        return contactService.addressToDTOList(contact.getAddresses());
    }
    
    /**
     * Obtém todos os endereços de um contato específico com paginação
     * Exemplo: GET /api/addresses/contacts/1/paginated?page=0&size=5&sort=cidade,asc
     */
    @GetMapping("/contacts/{contactId}/paginated")
    public PageResponseDTO<AddressDTO> getAddressesByContactPaginated(
            @PathVariable Long contactId,
            @PageableDefault(size = 10, sort = "cidade", direction = Sort.Direction.ASC) Pageable pageable) {
        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + contactId));
        
        Page<Address> addressPage = addressRepository.findByContactId(contactId, pageable);
        return new PageResponseDTO<>(addressPage.map(contactService::addressToDTO));
    }

    @Operation(summary = "Criar novo endereço", description = "Cria um novo endereço para um contato específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Endereço criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    @PostMapping("/contacts/{contactId}")
    @ResponseStatus(HttpStatus.CREATED)
    public AddressDTO createAddress(
            @Parameter(description = "ID do contato", example = "1")
            @PathVariable Long contactId, 
            @RequestBody @Valid AddressDTO addressDTO) {
        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + contactId));
        
        Address address = contactService.addressToEntity(addressDTO);
        address.setContact(contact);
        Address savedAddress = addressRepository.save(address);
        return contactService.addressToDTO(savedAddress);
    }

}

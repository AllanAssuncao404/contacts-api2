package br.ifsp.contacts.service;

import br.ifsp.contacts.dto.ContactDTO;
import br.ifsp.contacts.dto.AddressDTO;
import br.ifsp.contacts.model.Contact;
import br.ifsp.contacts.model.Address;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContactService {

    /**
     * Converte Contact para ContactDTO
     */
    public ContactDTO toDTO(Contact contact) {
        ContactDTO dto = new ContactDTO();
        dto.setId(contact.getId());
        dto.setNome(contact.getNome());
        dto.setEmail(contact.getEmail());
        dto.setTelefone(contact.getTelefone());
        
        if (contact.getAddresses() != null) {
            dto.setAddresses(contact.getAddresses().stream()
                .map(this::addressToDTO)
                .collect(Collectors.toList()));
        }
        
        return dto;
    }

    /**
     * Converte ContactDTO para Contact
     */
    public Contact toEntity(ContactDTO dto) {
        Contact contact = new Contact();
        // ID é gerenciado pelo JPA, não deve ser definido manualmente
        contact.setNome(dto.getNome());
        contact.setEmail(dto.getEmail());
        contact.setTelefone(dto.getTelefone());
        
        if (dto.getAddresses() != null) {
            contact.setAddresses(dto.getAddresses().stream()
                .map(this::addressToEntity)
                .collect(Collectors.toList()));
        }
        
        return contact;
    }

    /**
     * Converte Address para AddressDTO
     */
    public AddressDTO addressToDTO(Address address) {
        AddressDTO dto = new AddressDTO();
        dto.setId(address.getId());
        dto.setRua(address.getRua());
        dto.setCidade(address.getCidade());
        dto.setEstado(address.getEstado());
        dto.setCep(address.getCep());
        
        if (address.getContact() != null) {
            dto.setContactId(address.getContact().getId());
        }
        
        return dto;
    }

    /**
     * Converte AddressDTO para Address
     */
    public Address addressToEntity(AddressDTO dto) {
        Address address = new Address();
        // ID é gerenciado pelo JPA, não deve ser definido manualmente
        address.setRua(dto.getRua());
        address.setCidade(dto.getCidade());
        address.setEstado(dto.getEstado());
        address.setCep(dto.getCep());
        
        return address;
    }

    /**
     * Converte lista de Contact para lista de ContactDTO
     */
    public List<ContactDTO> toDTOList(List<Contact> contacts) {
        return contacts.stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    /**
     * Converte lista de Address para lista de AddressDTO
     */
    public List<AddressDTO> addressToDTOList(List<Address> addresses) {
        return addresses.stream()
            .map(this::addressToDTO)
            .collect(Collectors.toList());
    }
}

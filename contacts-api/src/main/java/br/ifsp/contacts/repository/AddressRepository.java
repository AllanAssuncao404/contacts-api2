package br.ifsp.contacts.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import br.ifsp.contacts.model.Address;
import java.util.List;

/**
 * Repositório para gerenciar operações CRUD da entidade Address
 */
public interface AddressRepository extends JpaRepository<Address, Long> {
    
    /**
     * Busca todos os endereços de um contato específico
     * @param contactId ID do contato
     * @return Lista de endereços do contato
     */
    List<Address> findByContactId(Long contactId);
    
    /**
     * Busca todos os endereços de um contato específico com paginação
     * @param contactId ID do contato
     * @param pageable Informações de paginação e ordenação
     * @return Página de endereços do contato
     */
    Page<Address> findByContactId(Long contactId, Pageable pageable);
}

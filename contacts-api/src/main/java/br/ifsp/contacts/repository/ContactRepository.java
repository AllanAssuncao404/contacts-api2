package br.ifsp.contacts.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import br.ifsp.contacts.model.Contact;
import java.util.List;

/**
 * Esta interface extende JpaRepository, que nos fornece métodos prontos 
 * para acessar e manipular dados no banco de dados. Basta especificar 
 * a classe de entidade (Contact) e o tipo da chave primária (Long).
 */
public interface ContactRepository extends JpaRepository<Contact, Long> {
    /**
     * Busca contatos que contenham o nome especificado (case-insensitive)
     * @param nome Nome ou parte do nome a ser buscado
     * @return Lista de contatos que correspondem ao critério de busca
     */
    @Query("SELECT c FROM Contact c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    List<Contact> findByNomeContainingIgnoreCase(@Param("nome") String nome);
    
    /**
     * Busca contatos que contenham o nome especificado com paginação (case-insensitive)
     * @param nome Nome ou parte do nome a ser buscado
     * @param pageable Informações de paginação e ordenação
     * @return Página de contatos que correspondem ao critério de busca
     */
    @Query("SELECT c FROM Contact c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    Page<Contact> findByNomeContainingIgnoreCase(@Param("nome") String nome, Pageable pageable);
}

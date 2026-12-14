// Pacote dos repositórios
package br.edu.ifsc.fln.lavacao.repository;

// Lista de resultados
import java.util.List;

// Métodos de CRUD prontos
import org.springframework.data.jpa.repository.JpaRepository;
// Componente do Spring
import org.springframework.stereotype.Repository;

// Entidade manipulada
import br.edu.ifsc.fln.lavacao.model.domain.Cor;

// Registra no Spring
@Repository
// Cuida da entidade Cor, cujo id é Integer
public interface CorRepository extends JpaRepository<Cor, Integer> {

    // SELECT * FROM cor ORDER BY nome ASC
    List<Cor> findAllByOrderByNomeAsc();

    // Já existe cor com este nome? (ignora maiúsculas/minúsculas)
    boolean existsByNomeIgnoreCase(String nome);

    // Já existe OUTRA cor (id diferente) com este nome?
    boolean existsByNomeIgnoreCaseAndIdNot(String nome, Integer id);
}

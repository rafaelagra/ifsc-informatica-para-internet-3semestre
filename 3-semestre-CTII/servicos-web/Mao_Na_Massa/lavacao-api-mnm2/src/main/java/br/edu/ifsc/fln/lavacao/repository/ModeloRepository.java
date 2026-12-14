// Pacote dos repositórios
package br.edu.ifsc.fln.lavacao.repository;

// Lista de resultados
import java.util.List;

// Métodos de CRUD prontos
import org.springframework.data.jpa.repository.JpaRepository;
// Componente do Spring
import org.springframework.stereotype.Repository;

// Entidade manipulada
import br.edu.ifsc.fln.lavacao.model.domain.Modelo;

// Registra no Spring
@Repository
// Cuida da entidade Modelo, cujo id é Integer
public interface ModeloRepository extends JpaRepository<Modelo, Integer> {

    // SELECT * FROM modelo ORDER BY descricao ASC
    List<Modelo> findAllByOrderByDescricaoAsc();

    // "Existe algum modelo cuja marca tem este id?"
    // MarcaId é lido pelo Spring como o caminho marca.id (navega pelo relacionamento).
    // Usado para impedir a exclusão de uma marca que ainda tem modelos.
    boolean existsByMarcaId(Integer marcaId);
}

// Pacote dos repositórios: os "arquivistas" que buscam e guardam fichas no banco
package br.edu.ifsc.fln.lavacao.repository;

// List = uma lista de resultados
import java.util.List;

// JpaRepository já traz pronto: save, findById, findAll, deleteById, existsById...
import org.springframework.data.jpa.repository.JpaRepository;
// Marca a interface como um componente do Spring (para ser injetada no service)
import org.springframework.stereotype.Repository;

// A entidade que este repositório manipula
import br.edu.ifsc.fln.lavacao.model.domain.Marca;

// Registra o repositório no Spring
@Repository
// <Marca, Integer> = "cuido de Marca, e o id dela é Integer"
public interface MarcaRepository extends JpaRepository<Marca, Integer> {

    // CONSULTA DERIVADA: o Spring lê o NOME do método e escreve o SQL sozinho.
    // findAll + ByOrderBy + Nome + Asc  ->  SELECT * FROM marca ORDER BY nome ASC
    List<Marca> findAllByOrderByNomeAsc();

    // exists + By + Nome + IgnoreCase  ->  "existe marca com este nome (sem diferenciar maiúsculas)?"
    // Usado no cadastro para impedir "Fiat" e "fiat" ao mesmo tempo
    boolean existsByNomeIgnoreCase(String nome);

    // Igual ao anterior, mas IGNORANDO a própria marca (AndIdNot).
    // Usado na atualização: a marca 3 pode continuar se chamando "Fiat",
    // mas não pode passar a se chamar o nome de OUTRA marca.
    boolean existsByNomeIgnoreCaseAndIdNot(String nome, Integer id);
}

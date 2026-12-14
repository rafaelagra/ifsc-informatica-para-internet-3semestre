// Pacote dos repositórios
package br.edu.ifsc.fln.lavacao.repository;

// Lista de resultados
import java.util.List;

// Métodos de CRUD prontos
import org.springframework.data.jpa.repository.JpaRepository;
// @Query permite escrever a consulta à mão, em JPQL
import org.springframework.data.jpa.repository.Query;
// @Param liga o parâmetro do método ao :nome dentro da consulta
import org.springframework.data.repository.query.Param;
// Componente do Spring
import org.springframework.stereotype.Repository;

// Entidade manipulada
import br.edu.ifsc.fln.lavacao.model.domain.Veiculo;

// Registra no Spring
@Repository
// Cuida da entidade Veiculo, cujo id é Integer
public interface VeiculoRepository extends JpaRepository<Veiculo, Integer> {

    // SELECT * FROM veiculo ORDER BY placa ASC
    List<Veiculo> findAllByOrderByPlacaAsc();

    // Já existe veículo com esta placa? (a placa é sempre gravada em maiúsculas)
    boolean existsByPlaca(String placa);

    // Já existe OUTRO veículo (id diferente) com esta placa?
    boolean existsByPlacaAndIdNot(String placa, Integer id);

    // Algum veículo usa esta cor? (caminho cor.id)
    boolean existsByCorId(Integer corId);

    // Algum veículo é deste modelo? (caminho modelo.id)
    boolean existsByModeloId(Integer modeloId);

    // CONSULTA PERSONALIZADA com @Query, escrita em JPQL.
    // JPQL parece SQL, mas fala de CLASSES e ATRIBUTOS (Veiculo, v.proprietario.id),
    // não de tabelas e colunas. O Hibernate traduz para o SQL do banco.
    // "case when ... then true else false end" transforma a contagem em sim/não.
    @Query("select case when count(v) > 0 then true else false end "
         + "from Veiculo v where v.proprietario.id = :clienteId")
    // @Param("clienteId") entrega o valor do parâmetro para o :clienteId da consulta
    boolean clientePossuiVeiculos(@Param("clienteId") Integer clienteId);
}

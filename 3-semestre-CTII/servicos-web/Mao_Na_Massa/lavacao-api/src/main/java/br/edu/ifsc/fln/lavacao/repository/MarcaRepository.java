//coloquei a interface no pacote repository, separado do domínio
package br.edu.ifsc.fln.lavacao.repository;

//importei a interface do spring Data JPA que ja traz os métodos de CRUD prontos
import org.springframework.data.jpa.repository.JpaRepository;

//importei a anotação que transforma a interface em um componente gerenciado pelo spring
import org.springframework.stereotype.Repository;

//importei a entidade que este repositório vai manipular
import br.edu.ifsc.fln.lavacao.model.domain.Marca;

//usei @Repository para o spring gerenciar esse componente e injetá-lo no meu controller
@Repository
//herdo de JpaRepository informando a entidade (Marca) e o tipo do id (Integer)
public interface MarcaRepository extends JpaRepository<Marca, Integer> {
    //não preciso escrever nada aqui: o spring data JPA me fornece findAll, findById, save, existsById, e gera as instruções SQL por mim
}

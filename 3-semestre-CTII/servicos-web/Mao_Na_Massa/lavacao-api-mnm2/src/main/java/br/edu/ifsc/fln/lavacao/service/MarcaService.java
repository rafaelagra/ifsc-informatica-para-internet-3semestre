// Pacote dos serviços: os "gerentes" que aplicam as regras da lavação
package br.edu.ifsc.fln.lavacao.service;

// Lista
import java.util.List;

// Copiador de objetos
import org.modelmapper.ModelMapper;
// @Service = componente do Spring que guarda regras de negócio
import org.springframework.stereotype.Service;
// @Transactional = tudo ou nada (se algo falhar no meio, o banco desfaz as alterações)
import org.springframework.transaction.annotation.Transactional;

// DTOs de entrada e saída
import br.edu.ifsc.fln.lavacao.dto.MarcaDTO;
import br.edu.ifsc.fln.lavacao.dto.MarcaInputDTO;
// Exceções personalizadas
import br.edu.ifsc.fln.lavacao.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.lavacao.exceptions.RegraNegocioException;
// Entidade
import br.edu.ifsc.fln.lavacao.model.domain.Marca;
// Repositórios
import br.edu.ifsc.fln.lavacao.repository.MarcaRepository;
import br.edu.ifsc.fln.lavacao.repository.ModeloRepository;
// Lombok: gera um construtor com todos os atributos "final"
import lombok.RequiredArgsConstructor;

// Registra a classe como serviço no Spring
@Service
// Gera: public MarcaService(MarcaRepository r, ModeloRepository m, ModelMapper mm) {...}
// O Spring usa esse construtor para ENTREGAR (injetar) os objetos de que o serviço precisa.
@RequiredArgsConstructor
public class MarcaService {

    // Arquivista das marcas
    private final MarcaRepository marcaRepository;
    // Arquivista dos modelos (para saber se a marca está em uso antes de excluir)
    private final ModeloRepository modeloRepository;
    // Copiador entidade <-> DTO
    private final ModelMapper modelMapper;

    // Lista todas as marcas em ordem alfabética.
    // readOnly = true avisa o banco que é só leitura (fica um pouco mais leve)
    @Transactional(readOnly = true)
    public List<MarcaDTO> listar() {
        // Busca as entidades ordenadas...
        return marcaRepository.findAllByOrderByNomeAsc().stream()
                // ...converte cada Marca em MarcaDTO...
                .map(marca -> modelMapper.map(marca, MarcaDTO.class))
                // ...e junta numa lista
                .toList();
    }

    // Busca uma marca pelo id e devolve como DTO
    @Transactional(readOnly = true)
    public MarcaDTO buscarPorId(Integer id) {
        // Reaproveita o método abaixo e converte para DTO
        return modelMapper.map(buscarEntidade(id), MarcaDTO.class);
    }

    // Busca a ENTIDADE Marca (usado aqui e pelo ModeloService).
    // Se não existir, dispara o alarme de 404.
    @Transactional(readOnly = true)
    public Marca buscarEntidade(Integer id) {
        // findById devolve um Optional: uma "caixa" que pode estar cheia ou vazia
        return marcaRepository.findById(id)
                // Se a caixa estiver vazia, lança a exceção com uma mensagem clara
                .orElseThrow(() -> new RecursoNaoEncontradoException("Marca de id " + id + " não encontrada"));
    }

    // Cadastra uma nova marca
    @Transactional
    public MarcaDTO inserir(MarcaInputDTO dto) {
        // Remove espaços sobrando no começo e no fim (" Fiat " -> "Fiat")
        String nome = dto.getNome().trim();
        // REGRA: não pode haver duas marcas com o mesmo nome
        if (marcaRepository.existsByNomeIgnoreCase(nome)) {
            throw new RegraNegocioException("Já existe uma marca com o nome '" + nome + "'");
        }
        // Copia os dados do formulário (DTO) para uma entidade nova
        Marca marca = modelMapper.map(dto, Marca.class);
        // Usa o nome já sem espaços
        marca.setNome(nome);
        // Grava no banco (INSERT) e recebe de volta a marca com o id gerado
        Marca salva = marcaRepository.save(marca);
        // Devolve como DTO
        return modelMapper.map(salva, MarcaDTO.class);
    }

    // Atualiza uma marca existente
    @Transactional
    public MarcaDTO atualizar(Integer id, MarcaInputDTO dto) {
        // Garante que a marca existe (senão, 404)
        Marca marca = buscarEntidade(id);
        // Limpa os espaços do nome
        String nome = dto.getNome().trim();
        // REGRA: o novo nome não pode pertencer a OUTRA marca
        if (marcaRepository.existsByNomeIgnoreCaseAndIdNot(nome, id)) {
            throw new RegraNegocioException("Já existe outra marca com o nome '" + nome + "'");
        }
        // Altera o nome da entidade buscada
        marca.setNome(nome);
        // Grava (UPDATE) e devolve como DTO
        return modelMapper.map(marcaRepository.save(marca), MarcaDTO.class);
    }

    // Remove uma marca
    @Transactional
    public void remover(Integer id) {
        // Garante que existe (senão, 404)
        Marca marca = buscarEntidade(id);
        // REGRA: não pode excluir marca que tem modelos (deixaria modelos "órfãos")
        if (modeloRepository.existsByMarcaId(id)) {
            throw new RegraNegocioException("A marca '" + marca.getNome()
                    + "' possui modelos cadastrados e não pode ser excluída");
        }
        // Exclui (DELETE)
        marcaRepository.delete(marca);
    }
}

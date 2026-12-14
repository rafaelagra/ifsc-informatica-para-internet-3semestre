// Pacote dos serviços
package br.edu.ifsc.fln.lavacao.service;

// Lista
import java.util.List;

// Copiador de objetos
import org.modelmapper.ModelMapper;
// Componente de serviço
import org.springframework.stereotype.Service;
// Transações
import org.springframework.transaction.annotation.Transactional;

// DTOs
import br.edu.ifsc.fln.lavacao.dto.CorDTO;
import br.edu.ifsc.fln.lavacao.dto.CorInputDTO;
// Exceções
import br.edu.ifsc.fln.lavacao.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.lavacao.exceptions.RegraNegocioException;
// Entidade
import br.edu.ifsc.fln.lavacao.model.domain.Cor;
// Repositórios
import br.edu.ifsc.fln.lavacao.repository.CorRepository;
import br.edu.ifsc.fln.lavacao.repository.VeiculoRepository;
// Lombok: construtor para injeção
import lombok.RequiredArgsConstructor;

// Serviço de cores (mesma estrutura do MarcaService)
@Service
@RequiredArgsConstructor
public class CorService {

    // Arquivista das cores
    private final CorRepository corRepository;
    // Arquivista dos veículos (para saber se a cor está em uso)
    private final VeiculoRepository veiculoRepository;
    // Copiador entidade <-> DTO
    private final ModelMapper modelMapper;

    // Lista todas as cores em ordem alfabética
    @Transactional(readOnly = true)
    public List<CorDTO> listar() {
        // Busca, converte cada uma em DTO e junta numa lista
        return corRepository.findAllByOrderByNomeAsc().stream()
                .map(cor -> modelMapper.map(cor, CorDTO.class))
                .toList();
    }

    // Busca uma cor pelo id, como DTO
    @Transactional(readOnly = true)
    public CorDTO buscarPorId(Integer id) {
        return modelMapper.map(buscarEntidade(id), CorDTO.class);
    }

    // Busca a entidade Cor (usado também pelo VeiculoService); 404 se não existir
    @Transactional(readOnly = true)
    public Cor buscarEntidade(Integer id) {
        return corRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cor de id " + id + " não encontrada"));
    }

    // Cadastra uma nova cor
    @Transactional
    public CorDTO inserir(CorInputDTO dto) {
        // Limpa espaços
        String nome = dto.getNome().trim();
        // REGRA: nome de cor não se repete
        if (corRepository.existsByNomeIgnoreCase(nome)) {
            throw new RegraNegocioException("Já existe uma cor com o nome '" + nome + "'");
        }
        // DTO -> entidade
        Cor cor = modelMapper.map(dto, Cor.class);
        // Nome limpo
        cor.setNome(nome);
        // Grava e devolve como DTO
        return modelMapper.map(corRepository.save(cor), CorDTO.class);
    }

    // Atualiza uma cor existente
    @Transactional
    public CorDTO atualizar(Integer id, CorInputDTO dto) {
        // 404 se não existir
        Cor cor = buscarEntidade(id);
        // Limpa espaços
        String nome = dto.getNome().trim();
        // REGRA: não pode usar o nome de OUTRA cor
        if (corRepository.existsByNomeIgnoreCaseAndIdNot(nome, id)) {
            throw new RegraNegocioException("Já existe outra cor com o nome '" + nome + "'");
        }
        // Altera e grava
        cor.setNome(nome);
        return modelMapper.map(corRepository.save(cor), CorDTO.class);
    }

    // Remove uma cor
    @Transactional
    public void remover(Integer id) {
        // 404 se não existir
        Cor cor = buscarEntidade(id);
        // REGRA: não pode excluir cor usada por algum veículo
        if (veiculoRepository.existsByCorId(id)) {
            throw new RegraNegocioException("A cor '" + cor.getNome()
                    + "' está em uso por veículos e não pode ser excluída");
        }
        // Exclui
        corRepository.delete(cor);
    }
}

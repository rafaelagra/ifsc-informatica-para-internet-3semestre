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
import br.edu.ifsc.fln.lavacao.dto.ClienteDTO;
import br.edu.ifsc.fln.lavacao.dto.ClienteInputDTO;
// Exceções
import br.edu.ifsc.fln.lavacao.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.lavacao.exceptions.RegraNegocioException;
// Entidade
import br.edu.ifsc.fln.lavacao.model.domain.Cliente;
// Repositórios
import br.edu.ifsc.fln.lavacao.repository.ClienteRepository;
import br.edu.ifsc.fln.lavacao.repository.VeiculoRepository;
// Lombok
import lombok.RequiredArgsConstructor;

// Serviço de clientes
@Service
@RequiredArgsConstructor
public class ClienteService {

    // Arquivista dos clientes
    private final ClienteRepository clienteRepository;
    // Arquivista dos veículos (para saber se o cliente ainda tem veículos)
    private final VeiculoRepository veiculoRepository;
    // Copiador entidade <-> DTO
    private final ModelMapper modelMapper;

    // Lista todos os clientes em ordem alfabética
    @Transactional(readOnly = true)
    public List<ClienteDTO> listar() {
        return clienteRepository.findAllByOrderByNomeAsc().stream()
                .map(cliente -> modelMapper.map(cliente, ClienteDTO.class))
                .toList();
    }

    // Busca um cliente pelo id, como DTO
    @Transactional(readOnly = true)
    public ClienteDTO buscarPorId(Integer id) {
        return modelMapper.map(buscarEntidade(id), ClienteDTO.class);
    }

    // Busca a entidade Cliente (usado também pelo VeiculoService); 404 se não existir
    @Transactional(readOnly = true)
    public Cliente buscarEntidade(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente de id " + id + " não encontrado"));
    }

    // Cadastra um novo cliente
    @Transactional
    public ClienteDTO inserir(ClienteInputDTO dto) {
        // Padroniza o e-mail: sem espaços e em minúsculas
        String email = dto.getEmail().trim().toLowerCase();
        // REGRA: e-mail não se repete entre clientes
        if (clienteRepository.existsByEmailIgnoreCase(email)) {
            throw new RegraNegocioException("Já existe um cliente com o e-mail '" + email + "'");
        }
        // DTO -> entidade
        Cliente cliente = modelMapper.map(dto, Cliente.class);
        // Dados padronizados
        cliente.setNome(dto.getNome().trim());
        cliente.setEmail(email);
        // A dataCadastro NÃO é preenchida aqui: o @PrePersist da entidade cuida disso
        return modelMapper.map(clienteRepository.save(cliente), ClienteDTO.class);
    }

    // Atualiza um cliente existente
    @Transactional
    public ClienteDTO atualizar(Integer id, ClienteInputDTO dto) {
        // 404 se não existir
        Cliente cliente = buscarEntidade(id);
        // Padroniza o e-mail
        String email = dto.getEmail().trim().toLowerCase();
        // REGRA: não pode usar o e-mail de OUTRO cliente
        if (clienteRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new RegraNegocioException("Já existe outro cliente com o e-mail '" + email + "'");
        }
        // Altera somente os campos editáveis (a dataCadastro original é preservada)
        cliente.setNome(dto.getNome().trim());
        cliente.setCelular(dto.getCelular());
        cliente.setEmail(email);
        // Grava e devolve
        return modelMapper.map(clienteRepository.save(cliente), ClienteDTO.class);
    }

    // Remove um cliente
    @Transactional
    public void remover(Integer id) {
        // 404 se não existir
        Cliente cliente = buscarEntidade(id);
        // REGRA: não pode excluir cliente que ainda é dono de veículos
        // (usa a consulta personalizada @Query do VeiculoRepository)
        if (veiculoRepository.clientePossuiVeiculos(id)) {
            throw new RegraNegocioException("O cliente '" + cliente.getNome()
                    + "' possui veículos cadastrados e não pode ser excluído");
        }
        // Exclui
        clienteRepository.delete(cliente);
    }
}

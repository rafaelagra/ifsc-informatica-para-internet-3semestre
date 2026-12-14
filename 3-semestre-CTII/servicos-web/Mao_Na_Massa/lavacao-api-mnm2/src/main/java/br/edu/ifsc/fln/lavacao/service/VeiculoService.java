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
import br.edu.ifsc.fln.lavacao.dto.VeiculoDTO;
import br.edu.ifsc.fln.lavacao.dto.VeiculoInputDTO;
// Exceções
import br.edu.ifsc.fln.lavacao.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.lavacao.exceptions.RegraNegocioException;
// Entidade
import br.edu.ifsc.fln.lavacao.model.domain.Veiculo;
// Repositório
import br.edu.ifsc.fln.lavacao.repository.VeiculoRepository;
// Lombok
import lombok.RequiredArgsConstructor;

// Serviço de veículos: o mais completo, porque o veículo depende de cor, modelo e cliente
@Service
@RequiredArgsConstructor
public class VeiculoService {

    // Arquivista dos veículos
    private final VeiculoRepository veiculoRepository;
    // Serviços das "peças" do veículo (cada um sabe buscar a sua e responder 404)
    private final CorService corService;
    private final ModeloService modeloService;
    private final ClienteService clienteService;
    // Copiador
    private final ModelMapper modelMapper;

    // Lista todos os veículos ordenados pela placa
    @Transactional(readOnly = true)
    public List<VeiculoDTO> listar() {
        return veiculoRepository.findAllByOrderByPlacaAsc().stream()
                .map(veiculo -> modelMapper.map(veiculo, VeiculoDTO.class))
                .toList();
    }

    // Busca um veículo pelo id, como DTO
    @Transactional(readOnly = true)
    public VeiculoDTO buscarPorId(Integer id) {
        return modelMapper.map(buscarEntidade(id), VeiculoDTO.class);
    }

    // Busca a entidade Veiculo; 404 se não existir
    @Transactional(readOnly = true)
    public Veiculo buscarEntidade(Integer id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Veículo de id " + id + " não encontrado"));
    }

    // Cadastra um novo veículo
    @Transactional
    public VeiculoDTO inserir(VeiculoInputDTO dto) {
        // Padroniza a placa: "abc-1234" vira "ABC1234"
        String placa = normalizarPlaca(dto.getPlaca());
        // REGRA: placa não se repete
        if (veiculoRepository.existsByPlaca(placa)) {
            throw new RegraNegocioException("Já existe um veículo com a placa " + placa);
        }
        // Cria a entidade e preenche
        Veiculo veiculo = new Veiculo();
        preencher(veiculo, dto, placa);
        // Grava e devolve como DTO
        return modelMapper.map(veiculoRepository.save(veiculo), VeiculoDTO.class);
    }

    // Atualiza um veículo existente
    @Transactional
    public VeiculoDTO atualizar(Integer id, VeiculoInputDTO dto) {
        // 404 se não existir
        Veiculo veiculo = buscarEntidade(id);
        // Padroniza a placa
        String placa = normalizarPlaca(dto.getPlaca());
        // REGRA: a placa não pode pertencer a OUTRO veículo
        if (veiculoRepository.existsByPlacaAndIdNot(placa, id)) {
            throw new RegraNegocioException("Já existe outro veículo com a placa " + placa);
        }
        // Sobrescreve os dados
        preencher(veiculo, dto, placa);
        // Grava e devolve
        return modelMapper.map(veiculoRepository.save(veiculo), VeiculoDTO.class);
    }

    // Remove um veículo (não há regra impedindo: nada depende dele)
    @Transactional
    public void remover(Integer id) {
        // 404 se não existir; senão, exclui
        veiculoRepository.delete(buscarEntidade(id));
    }

    // Copia os dados do DTO para a entidade, buscando as peças verdadeiras no banco
    private void preencher(Veiculo veiculo, VeiculoInputDTO dto, String placa) {
        // Placa padronizada
        veiculo.setPlaca(placa);
        // Observações: se vier texto, tira os espaços; se vier nulo, continua nulo
        veiculo.setObservacoes(dto.getObservacoes() == null ? null : dto.getObservacoes().trim());
        // Cada busca abaixo responde 404 sozinha se o id não existir
        veiculo.setCor(corService.buscarEntidade(dto.getCor().getId()));
        veiculo.setModelo(modeloService.buscarEntidade(dto.getModelo().getId()));
        veiculo.setProprietario(clienteService.buscarEntidade(dto.getProprietario().getId()));
    }

    // Padroniza a placa: maiúsculas, sem hífen e sem espaços ("abc-1234 " -> "ABC1234")
    private String normalizarPlaca(String placa) {
        return placa.trim().toUpperCase().replace("-", "");
    }
}

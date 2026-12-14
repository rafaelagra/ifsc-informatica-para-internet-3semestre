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
import br.edu.ifsc.fln.lavacao.dto.ModeloDTO;
import br.edu.ifsc.fln.lavacao.dto.ModeloInputDTO;
// Exceções
import br.edu.ifsc.fln.lavacao.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.lavacao.exceptions.RegraNegocioException;
// Entidades
import br.edu.ifsc.fln.lavacao.model.domain.Marca;
import br.edu.ifsc.fln.lavacao.model.domain.Modelo;
import br.edu.ifsc.fln.lavacao.model.domain.Motor;
// Repositórios
import br.edu.ifsc.fln.lavacao.repository.ModeloRepository;
import br.edu.ifsc.fln.lavacao.repository.VeiculoRepository;
// Lombok
import lombok.RequiredArgsConstructor;

// Serviço de modelos
@Service
@RequiredArgsConstructor
public class ModeloService {

    // Arquivista dos modelos
    private final ModeloRepository modeloRepository;
    // Arquivista dos veículos (para saber se o modelo está em uso)
    private final VeiculoRepository veiculoRepository;
    // Outro serviço: usado para buscar a marca (e reaproveitar o 404 dela)
    private final MarcaService marcaService;
    // Copiador
    private final ModelMapper modelMapper;

    // Lista todos os modelos em ordem alfabética
    @Transactional(readOnly = true)
    public List<ModeloDTO> listar() {
        return modeloRepository.findAllByOrderByDescricaoAsc().stream()
                .map(modelo -> modelMapper.map(modelo, ModeloDTO.class))
                .toList();
    }

    // Busca um modelo pelo id, como DTO
    @Transactional(readOnly = true)
    public ModeloDTO buscarPorId(Integer id) {
        return modelMapper.map(buscarEntidade(id), ModeloDTO.class);
    }

    // Busca a entidade Modelo (usado também pelo VeiculoService); 404 se não existir
    @Transactional(readOnly = true)
    public Modelo buscarEntidade(Integer id) {
        return modeloRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Modelo de id " + id + " não encontrado"));
    }

    // Cadastra um novo modelo
    @Transactional
    public ModeloDTO inserir(ModeloInputDTO dto) {
        // Cria uma entidade vazia e preenche com os dados do DTO
        Modelo modelo = new Modelo();
        preencher(modelo, dto);
        // Grava e devolve como DTO
        return modelMapper.map(modeloRepository.save(modelo), ModeloDTO.class);
    }

    // Atualiza um modelo existente
    @Transactional
    public ModeloDTO atualizar(Integer id, ModeloInputDTO dto) {
        // 404 se não existir
        Modelo modelo = buscarEntidade(id);
        // Sobrescreve os dados com os do DTO
        preencher(modelo, dto);
        // Grava e devolve
        return modelMapper.map(modeloRepository.save(modelo), ModeloDTO.class);
    }

    // Remove um modelo
    @Transactional
    public void remover(Integer id) {
        // 404 se não existir
        Modelo modelo = buscarEntidade(id);
        // REGRA: não pode excluir modelo usado por algum veículo
        if (veiculoRepository.existsByModeloId(id)) {
            throw new RegraNegocioException("O modelo '" + modelo.getDescricao()
                    + "' está em uso por veículos e não pode ser excluído");
        }
        // Exclui
        modeloRepository.delete(modelo);
    }

    // Método auxiliar (private = só esta classe usa): copia o DTO para a entidade.
    // Usado no inserir e no atualizar, para não repetir código.
    private void preencher(Modelo modelo, ModeloInputDTO dto) {
        // Descrição sem espaços sobrando
        modelo.setDescricao(dto.getDescricao().trim());
        // Categoria escolhida
        modelo.setCategoria(dto.getCategoria());
        // Converte o MotorDTO em Motor com o ModelMapper (potencia e tipoCombustivel)
        modelo.setMotor(modelMapper.map(dto.getMotor(), Motor.class));
        // O DTO traz só o id da marca. Buscamos a marca DE VERDADE no banco:
        // se o id não existir, o MarcaService já responde 404 "Marca de id X não encontrada".
        Marca marca = marcaService.buscarEntidade(dto.getMarca().getId());
        // Liga o modelo à marca encontrada
        modelo.setMarca(marca);
    }
}

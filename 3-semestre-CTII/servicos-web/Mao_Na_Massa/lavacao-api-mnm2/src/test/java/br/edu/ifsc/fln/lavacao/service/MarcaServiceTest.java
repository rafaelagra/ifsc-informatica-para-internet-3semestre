// Mesmo pacote do MarcaService, mas na pasta de testes
package br.edu.ifsc.fln.lavacao.service;

// Afirmações do AssertJ ("eu afirmo que...")
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
// Ferramentas do Mockito para simular comportamentos
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Optional (caixa que pode estar vazia)
import java.util.Optional;

// JUnit 5: marca métodos de teste e prepara cada teste
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
// Mockito: cria objetos "dublês"
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
// ModelMapper real
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;

// Classes testadas
import br.edu.ifsc.fln.lavacao.dto.MarcaDTO;
import br.edu.ifsc.fln.lavacao.dto.MarcaInputDTO;
import br.edu.ifsc.fln.lavacao.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.lavacao.exceptions.RegraNegocioException;
import br.edu.ifsc.fln.lavacao.model.domain.Marca;
import br.edu.ifsc.fln.lavacao.repository.MarcaRepository;
import br.edu.ifsc.fln.lavacao.repository.ModeloRepository;

// TESTE UNITÁRIO: testa SÓ o MarcaService, sem banco e sem servidor.
// Os repositórios são substituídos por "dublês" (mocks), como num ensaio
// de teatro em que um colega lê as falas do ator que faltou.
@ExtendWith(MockitoExtension.class)
class MarcaServiceTest {

    // Dublê do repositório de marcas
    @Mock
    private MarcaRepository marcaRepository;

    // Dublê do repositório de modelos
    @Mock
    private ModeloRepository modeloRepository;

    // O serviço de verdade que será testado
    private MarcaService marcaService;

    // Executado antes de CADA teste: monta um serviço novinho
    @BeforeEach
    void preparar() {
        // ModelMapper real, configurado igual ao da aplicação
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        // Serviço recebendo os dublês
        marcaService = new MarcaService(marcaRepository, modeloRepository, modelMapper);
    }

    // Cenário 1: cadastrar uma marca nova com sucesso
    @Test
    void deveInserirMarcaQuandoNomeNaoExiste() {
        // PREPARA: o dublê diz que o nome ainda não existe...
        when(marcaRepository.existsByNomeIgnoreCase("Fiat")).thenReturn(false);
        // ...e que, ao salvar, devolve a marca com id 1
        when(marcaRepository.save(any(Marca.class))).thenAnswer(invocacao -> {
            Marca marca = invocacao.getArgument(0);
            marca.setId(1);
            return marca;
        });
        // Formulário de entrada com espaços sobrando
        MarcaInputDTO dto = new MarcaInputDTO();
        dto.setNome("  Fiat  ");

        // EXECUTA
        MarcaDTO resultado = marcaService.inserir(dto);

        // CONFERE: id gerado e nome sem espaços
        assertThat(resultado.getId()).isEqualTo(1);
        assertThat(resultado.getNome()).isEqualTo("Fiat");
    }

    // Cenário 2: tentar cadastrar marca repetida deve ser barrado
    @Test
    void deveRecusarMarcaComNomeDuplicado() {
        // PREPARA: o dublê diz que "Fiat" já existe
        when(marcaRepository.existsByNomeIgnoreCase("Fiat")).thenReturn(true);
        MarcaInputDTO dto = new MarcaInputDTO();
        dto.setNome("Fiat");

        // EXECUTA e CONFERE: deve lançar RegraNegocioException
        assertThatThrownBy(() -> marcaService.inserir(dto))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("Já existe uma marca");
        // E o save NUNCA pode ter sido chamado
        verify(marcaRepository, never()).save(any(Marca.class));
    }

    // Cenário 3: buscar id inexistente deve dar "não encontrado"
    @Test
    void deveLancarNaoEncontradoQuandoIdNaoExiste() {
        // PREPARA: o dublê devolve a caixa vazia
        when(marcaRepository.findById(99)).thenReturn(Optional.empty());

        // EXECUTA e CONFERE
        assertThatThrownBy(() -> marcaService.buscarPorId(99))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Marca de id 99 não encontrada");
    }

    // Cenário 4: não pode excluir marca que tem modelos
    @Test
    void deveRecusarExclusaoDeMarcaComModelos() {
        // PREPARA: a marca 1 existe e tem modelos
        Marca chevrolet = new Marca();
        chevrolet.setId(1);
        chevrolet.setNome("Chevrolet");
        when(marcaRepository.findById(1)).thenReturn(Optional.of(chevrolet));
        when(modeloRepository.existsByMarcaId(1)).thenReturn(true);

        // EXECUTA e CONFERE
        assertThatThrownBy(() -> marcaService.remover(1))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("possui modelos");
        // O delete nunca pode ter acontecido
        verify(marcaRepository, never()).delete(any(Marca.class));
    }
}

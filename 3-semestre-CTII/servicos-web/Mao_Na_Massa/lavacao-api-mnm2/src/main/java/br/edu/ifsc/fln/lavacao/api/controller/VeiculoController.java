// Pacote dos controllers: os "atendentes do balcão" que recebem as requisições HTTP
package br.edu.ifsc.fln.lavacao.api.controller;

// Lista
import java.util.List;

// Códigos HTTP
import org.springframework.http.HttpStatus;
// Anotações do Spring Web que ligam endereços e verbos HTTP aos métodos
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// DTOs de entrada e saída
import br.edu.ifsc.fln.lavacao.dto.VeiculoDTO;
import br.edu.ifsc.fln.lavacao.dto.VeiculoInputDTO;
// O serviço que faz o trabalho de verdade
import br.edu.ifsc.fln.lavacao.service.VeiculoService;
// Anotações do Swagger para documentar cada endpoint
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
// @Valid = "confira o DTO com as regras de Bean Validation antes de entrar no método"
import jakarta.validation.Valid;
// Lombok: construtor para injeção do service
import lombok.RequiredArgsConstructor;

// @RestController = os métodos desta classe respondem requisições HTTP com JSON
@RestController
// Todos os endereços desta classe começam com /veiculos
@RequestMapping("/veiculos")
// Swagger: agrupa estes endpoints sob o título "Veículos" na página de documentação
@Tag(name = "Veículos", description = "Cadastro de veículos")
// Lombok: gera o construtor que recebe o VeiculoService
@RequiredArgsConstructor
public class VeiculoController {

    // O controller NÃO tem regra de negócio: só recebe o pedido e repassa ao serviço
    private final VeiculoService veiculoService;

    // GET /veiculos -> lista todos (200 OK)
    @GetMapping
    @Operation(summary = "Lista todos os veículos")
    public List<VeiculoDTO> listar() {
        return veiculoService.listar();
    }

    // GET /veiculos/{id} -> busca pelo id (200 OK ou 404 Not Found)
    @GetMapping("/{id}")
    @Operation(summary = "Consulta um veículo pelo id")
    // @PathVariable("id") pega o {id} do endereço: em /veiculos/3, id = 3
    public VeiculoDTO buscar(@PathVariable("id") Integer id) {
        return veiculoService.buscarPorId(id);
    }

    // POST /veiculos -> cadastra (201 Created, 400 se inválido, 409 se ferir regra)
    @PostMapping
    // Por padrão o Spring responderia 200; @ResponseStatus troca para 201 Created
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um novo veículo")
    // @RequestBody converte o JSON recebido no DTO; @Valid aplica as validações dele
    public VeiculoDTO inserir(@Valid @RequestBody VeiculoInputDTO dto) {
        return veiculoService.inserir(dto);
    }

    // PUT /veiculos/{id} -> atualiza (200 OK, 400, 404 ou 409)
    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um veículo existente")
    public VeiculoDTO atualizar(@PathVariable("id") Integer id, @Valid @RequestBody VeiculoInputDTO dto) {
        return veiculoService.atualizar(id, dto);
    }

    // DELETE /veiculos/{id} -> remove (204 No Content, 404 ou 409)
    @DeleteMapping("/{id}")
    // 204 = "deu certo e não há nada para mostrar"
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove um veículo pelo id")
    public void remover(@PathVariable("id") Integer id) {
        veiculoService.remover(id);
    }
}

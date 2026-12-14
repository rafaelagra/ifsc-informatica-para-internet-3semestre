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
import br.edu.ifsc.fln.lavacao.dto.CorDTO;
import br.edu.ifsc.fln.lavacao.dto.CorInputDTO;
// O serviço que faz o trabalho de verdade
import br.edu.ifsc.fln.lavacao.service.CorService;
// Anotações do Swagger para documentar cada endpoint
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
// @Valid = "confira o DTO com as regras de Bean Validation antes de entrar no método"
import jakarta.validation.Valid;
// Lombok: construtor para injeção do service
import lombok.RequiredArgsConstructor;

// @RestController = os métodos desta classe respondem requisições HTTP com JSON
@RestController
// Todos os endereços desta classe começam com /cores
@RequestMapping("/cores")
// Swagger: agrupa estes endpoints sob o título "Cores" na página de documentação
@Tag(name = "Cores", description = "Cadastro de cores")
// Lombok: gera o construtor que recebe o CorService
@RequiredArgsConstructor
public class CorController {

    // O controller NÃO tem regra de negócio: só recebe o pedido e repassa ao serviço
    private final CorService corService;

    // GET /cores -> lista todos (200 OK)
    @GetMapping
    @Operation(summary = "Lista todas as cores")
    public List<CorDTO> listar() {
        return corService.listar();
    }

    // GET /cores/{id} -> busca pelo id (200 OK ou 404 Not Found)
    @GetMapping("/{id}")
    @Operation(summary = "Consulta uma cor pelo id")
    // @PathVariable("id") pega o {id} do endereço: em /cores/3, id = 3
    public CorDTO buscar(@PathVariable("id") Integer id) {
        return corService.buscarPorId(id);
    }

    // POST /cores -> cadastra (201 Created, 400 se inválido, 409 se ferir regra)
    @PostMapping
    // Por padrão o Spring responderia 200; @ResponseStatus troca para 201 Created
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra uma nova cor")
    // @RequestBody converte o JSON recebido no DTO; @Valid aplica as validações dele
    public CorDTO inserir(@Valid @RequestBody CorInputDTO dto) {
        return corService.inserir(dto);
    }

    // PUT /cores/{id} -> atualiza (200 OK, 400, 404 ou 409)
    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma cor existente")
    public CorDTO atualizar(@PathVariable("id") Integer id, @Valid @RequestBody CorInputDTO dto) {
        return corService.atualizar(id, dto);
    }

    // DELETE /cores/{id} -> remove (204 No Content, 404 ou 409)
    @DeleteMapping("/{id}")
    // 204 = "deu certo e não há nada para mostrar"
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove uma cor pelo id")
    public void remover(@PathVariable("id") Integer id) {
        corService.remover(id);
    }
}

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
import br.edu.ifsc.fln.lavacao.dto.ClienteDTO;
import br.edu.ifsc.fln.lavacao.dto.ClienteInputDTO;
// O serviço que faz o trabalho de verdade
import br.edu.ifsc.fln.lavacao.service.ClienteService;
// Anotações do Swagger para documentar cada endpoint
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
// @Valid = "confira o DTO com as regras de Bean Validation antes de entrar no método"
import jakarta.validation.Valid;
// Lombok: construtor para injeção do service
import lombok.RequiredArgsConstructor;

// @RestController = os métodos desta classe respondem requisições HTTP com JSON
@RestController
// Todos os endereços desta classe começam com /clientes
@RequestMapping("/clientes")
// Swagger: agrupa estes endpoints sob o título "Clientes" na página de documentação
@Tag(name = "Clientes", description = "Cadastro de clientes")
// Lombok: gera o construtor que recebe o ClienteService
@RequiredArgsConstructor
public class ClienteController {

    // O controller NÃO tem regra de negócio: só recebe o pedido e repassa ao serviço
    private final ClienteService clienteService;

    // GET /clientes -> lista todos (200 OK)
    @GetMapping
    @Operation(summary = "Lista todos os clientes")
    public List<ClienteDTO> listar() {
        return clienteService.listar();
    }

    // GET /clientes/{id} -> busca pelo id (200 OK ou 404 Not Found)
    @GetMapping("/{id}")
    @Operation(summary = "Consulta um cliente pelo id")
    // @PathVariable("id") pega o {id} do endereço: em /clientes/3, id = 3
    public ClienteDTO buscar(@PathVariable("id") Integer id) {
        return clienteService.buscarPorId(id);
    }

    // POST /clientes -> cadastra (201 Created, 400 se inválido, 409 se ferir regra)
    @PostMapping
    // Por padrão o Spring responderia 200; @ResponseStatus troca para 201 Created
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um novo cliente")
    // @RequestBody converte o JSON recebido no DTO; @Valid aplica as validações dele
    public ClienteDTO inserir(@Valid @RequestBody ClienteInputDTO dto) {
        return clienteService.inserir(dto);
    }

    // PUT /clientes/{id} -> atualiza (200 OK, 400, 404 ou 409)
    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um cliente existente")
    public ClienteDTO atualizar(@PathVariable("id") Integer id, @Valid @RequestBody ClienteInputDTO dto) {
        return clienteService.atualizar(id, dto);
    }

    // DELETE /clientes/{id} -> remove (204 No Content, 404 ou 409)
    @DeleteMapping("/{id}")
    // 204 = "deu certo e não há nada para mostrar"
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove um cliente pelo id")
    public void remover(@PathVariable("id") Integer id) {
        clienteService.remover(id);
    }
}

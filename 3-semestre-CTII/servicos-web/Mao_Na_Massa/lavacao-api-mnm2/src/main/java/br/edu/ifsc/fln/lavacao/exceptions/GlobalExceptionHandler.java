// Pacote das exceções
package br.edu.ifsc.fln.lavacao.exceptions;

// Data e hora atuais
import java.time.LocalDateTime;
// Listas
import java.util.List;

// Exceção lançada pelo banco quando uma restrição (unique, not null, FK) é violada
import org.springframework.dao.DataIntegrityViolationException;
// Códigos HTTP (404, 409...)
import org.springframework.http.HttpStatus;
// Resposta HTTP completa (status + corpo)
import org.springframework.http.ResponseEntity;
// Exceção lançada quando o JSON enviado está malformado ou tem valor inválido (ex.: enum inexistente)
import org.springframework.http.converter.HttpMessageNotReadableException;
// Exceção lançada quando o @Valid encontra campos inválidos no DTO
import org.springframework.web.bind.MethodArgumentNotValidException;
// Marca um método como "tratador" de um tipo de exceção
import org.springframework.web.bind.annotation.ExceptionHandler;
// Transforma a classe num "tratador global" de erros de todos os controllers
import org.springframework.web.bind.annotation.RestControllerAdvice;
// Exceção lançada quando o tipo do parâmetro da URL está errado (ex.: /marcas/abc)
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

// Dá acesso aos dados da requisição (para saber o caminho chamado)
import jakarta.servlet.http.HttpServletRequest;

// @RestControllerAdvice = "central de atendimento de problemas".
// Qualquer exceção que escapar de QUALQUER controller passa por aqui antes de virar resposta.
// Sem esta classe, o cliente receberia erros genéricos e confusos (ex.: 500 com stack trace).
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Trata o "não encontrei" -> 404
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tratarNaoEncontrado(RecursoNaoEncontradoException ex,
                                                            HttpServletRequest requisicao) {
        // Monta a resposta padrão com status 404 e a mensagem da exceção
        return montar(HttpStatus.NOT_FOUND, "Não encontrado", ex.getMessage(), requisicao, List.of());
    }

    // Trata violações de regra de negócio -> 409
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResposta> tratarRegraNegocio(RegraNegocioException ex,
                                                           HttpServletRequest requisicao) {
        // 409 Conflict = "o pedido conflita com o estado atual dos dados"
        return montar(HttpStatus.CONFLICT, "Regra de negócio violada", ex.getMessage(), requisicao, List.of());
    }

    // Trata erros do Bean Validation (@NotBlank, @Email, @Pattern...) -> 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarValidacao(MethodArgumentNotValidException ex,
                                                        HttpServletRequest requisicao) {
        // Percorre cada campo reprovado e cria um CampoErro com o nome e a mensagem dele
        List<ErroResposta.CampoErro> campos = ex.getBindingResult().getFieldErrors().stream()
                // Para cada erro de campo, cria o objeto com o nome do campo e a mensagem definida no DTO
                .map(erro -> new ErroResposta.CampoErro(erro.getField(), erro.getDefaultMessage()))
                // Junta tudo numa lista
                .toList();
        // 400 Bad Request = "o pedido veio com dados errados"
        return montar(HttpStatus.BAD_REQUEST, "Requisição inválida",
                "Um ou mais campos estão inválidos. Corrija e tente novamente.", requisicao, campos);
    }

    // Trata JSON ilegível ou com valor impossível (ex.: "categoria": "ENORME") -> 400
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResposta> tratarJsonInvalido(HttpMessageNotReadableException ex,
                                                           HttpServletRequest requisicao) {
        // Mensagem genérica e amigável (a mensagem técnica original é difícil de ler)
        return montar(HttpStatus.BAD_REQUEST, "Requisição inválida",
                "O corpo da requisição está malformado ou contém um valor não permitido "
              + "(verifique vírgulas, aspas e os valores aceitos para categoria e tipoCombustivel).",
                requisicao, List.of());
    }

    // Trata id com formato errado na URL (ex.: /marcas/abc) -> 400
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErroResposta> tratarTipoParametro(MethodArgumentTypeMismatchException ex,
                                                            HttpServletRequest requisicao) {
        // Informa qual parâmetro veio com o tipo errado
        return montar(HttpStatus.BAD_REQUEST, "Requisição inválida",
                "O parâmetro '" + ex.getName() + "' deve ser um número inteiro.", requisicao, List.of());
    }

    // "Rede de segurança": se alguma restrição do banco escapar das regras do service -> 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroResposta> tratarIntegridade(DataIntegrityViolationException ex,
                                                          HttpServletRequest requisicao) {
        // Não expõe detalhes do banco para o cliente, só uma mensagem compreensível
        return montar(HttpStatus.CONFLICT, "Violação de integridade",
                "A operação viola uma restrição do banco de dados (dado duplicado ou registro em uso).",
                requisicao, List.of());
    }

    // Método auxiliar: monta o ErroResposta e o embrulha numa ResponseEntity com o status certo.
    // Evita repetir o mesmo código em todos os tratadores acima.
    private ResponseEntity<ErroResposta> montar(HttpStatus status, String erro, String mensagem,
                                                HttpServletRequest requisicao,
                                                List<ErroResposta.CampoErro> campos) {
        // Preenche o "formulário de reclamação"
        ErroResposta corpo = new ErroResposta(
                LocalDateTime.now(),          // quando
                status.value(),               // código numérico (ex.: 404)
                erro,                         // nome curto
                mensagem,                     // explicação
                requisicao.getRequestURI(),   // caminho chamado
                campos);                      // campos inválidos (ou lista vazia)
        // Devolve com o status HTTP correspondente
        return ResponseEntity.status(status).body(corpo);
    }
}

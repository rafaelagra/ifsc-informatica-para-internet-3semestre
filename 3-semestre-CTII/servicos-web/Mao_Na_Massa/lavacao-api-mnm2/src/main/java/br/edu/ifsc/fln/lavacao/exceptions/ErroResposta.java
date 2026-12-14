// Pacote das exceções
package br.edu.ifsc.fln.lavacao.exceptions;

// Data e hora do erro
import java.time.LocalDateTime;
// Lista de erros de campo
import java.util.List;

// Lombok: gera getters (o Jackson usa os getters para montar o JSON)
import lombok.Getter;
// Lombok: gera um construtor com todos os atributos, na ordem em que aparecem
import lombok.AllArgsConstructor;

// Esta classe é o "formulário padrão de reclamação" da API:
// todo erro volta para o cliente com o mesmo formato JSON, por exemplo:
// { "dataHora": "...", "status": 404, "erro": "Não encontrado",
//   "mensagem": "Marca de id 99 não encontrada", "caminho": "/marcas/99", "campos": [] }
@Getter
@AllArgsConstructor
public class ErroResposta {

    // Momento em que o erro aconteceu
    private LocalDateTime dataHora;

    // Código HTTP (400, 404, 409...)
    private int status;

    // Nome curto do erro ("Requisição inválida", "Não encontrado"...)
    private String erro;

    // Explicação amigável para quem chamou a API
    private String mensagem;

    // Endereço que foi chamado (ex.: /veiculos/5)
    private String caminho;

    // Lista de campos com problema (preenchida só em erros de validação)
    private List<CampoErro> campos;

    // Classe interna que descreve UM campo inválido: { "campo": "placa", "mensagem": "..." }
    @Getter
    @AllArgsConstructor
    public static class CampoErro {
        // Nome do campo no JSON
        private String campo;
        // O que está errado nele
        private String mensagem;
    }
}

// Pacote das exceções: os "alarmes" personalizados da aplicação
package br.edu.ifsc.fln.lavacao.exceptions;

// Exceção disparada quando algo procurado pelo id não existe (vira HTTP 404).
// "extends RuntimeException" = exceção NÃO verificada: o Java não obriga
// ninguém a escrever try/catch para ela. Quem a trata é o GlobalExceptionHandler.
public class RecursoNaoEncontradoException extends RuntimeException {

    // Identificador de versão exigido por classes "serializáveis" (boa prática; evita aviso)
    private static final long serialVersionUID = 1L;

    // Construtor que recebe a mensagem explicando o que não foi encontrado
    public RecursoNaoEncontradoException(String mensagem) {
        // Repassa a mensagem para a classe mãe guardar (getMessage() a devolve depois)
        super(mensagem);
    }
}

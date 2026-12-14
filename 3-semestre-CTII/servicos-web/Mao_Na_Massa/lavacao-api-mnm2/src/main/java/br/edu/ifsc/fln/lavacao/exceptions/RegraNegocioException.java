// Pacote das exceções
package br.edu.ifsc.fln.lavacao.exceptions;

// Exceção disparada quando um pedido fere uma regra da lavação (vira HTTP 409 Conflict).
// Exemplos: placa repetida, marca duplicada, excluir cor que ainda está em uso.
public class RegraNegocioException extends RuntimeException {

    // Identificador de versão (boa prática)
    private static final long serialVersionUID = 1L;

    // Construtor que recebe a explicação da regra violada
    public RegraNegocioException(String mensagem) {
        // Guarda a mensagem na classe mãe
        super(mensagem);
    }
}

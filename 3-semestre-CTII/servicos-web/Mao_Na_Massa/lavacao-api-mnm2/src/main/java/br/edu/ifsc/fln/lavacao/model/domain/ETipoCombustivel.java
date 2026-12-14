// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// Lombok: getter e construtor gerados automaticamente
import lombok.AllArgsConstructor;
import lombok.Getter;

// @Getter gera getDescricao()
@Getter
// @AllArgsConstructor gera o construtor privado ETipoCombustivel(String descricao)
@AllArgsConstructor
// Lista fechada de combustíveis que um motor pode usar (conforme o diagrama de classes)
public enum ETipoCombustivel {

    // Cada constante com sua descrição para exibição
    GASOLINA("Gasolina"),
    ETANOL("Etanol"),
    FLEX("Flex"),
    DIESEL("Diesel"),
    GNV("GNV"),
    OUTRO("Outro");

    // Texto legível do combustível
    private final String descricao;
}

// Pacote de domínio: onde moram as "peças" que representam o negócio da lavação
package br.edu.ifsc.fln.lavacao.model.domain;

// Lombok: gera o getter da descrição
import lombok.Getter;
// Lombok: gera o construtor que recebe a descrição (em enum ele é sempre privado)
import lombok.AllArgsConstructor;

// @Getter cria getDescricao() automaticamente
@Getter
// @AllArgsConstructor cria ECategoria(String descricao), usado por cada constante abaixo
@AllArgsConstructor
// enum = lista FECHADA de valores possíveis; ninguém consegue inventar uma categoria nova em tempo de execução
public enum ECategoria {

    // Cada constante recebe um texto "bonito" para exibição (com acento, por exemplo)
    PEQUENO("Pequeno"),
    MEDIO("Médio"),
    GRANDE("Grande"),
    MOTO("Moto"),
    PADRAO("Padrão");

    // Texto legível da categoria; final porque nunca muda depois de criado
    private final String descricao;
}

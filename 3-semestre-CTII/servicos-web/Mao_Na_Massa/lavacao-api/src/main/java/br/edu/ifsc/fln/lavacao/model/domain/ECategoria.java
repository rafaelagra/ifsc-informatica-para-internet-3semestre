//coloquei meu enum no pacote de domínio, junto com as entidades
package br.edu.ifsc.fln.lavacao.model.domain;

//criei o enum ECategoria com as categorias de veículos do diagrama
public enum ECategoria {
    //declarei cada constante passando uma descrição legível para o construtor
    PEQUENO("Pequeno"), MEDIO("Médio"), GRANDE("Grande"), MOTO("Moto"), PADRAO("Padrão");

    //guardei a descrição de cada constante nesse atributo
    private String descricao;

    //deixei o construtor privado porque só o próprio enum pode criar as suas constantes
    private ECategoria(String descricao) {
        this.descricao = descricao;
    }

    //criei o getter para conseguir ler a descrição quando eu precisar
    public String getDescricao() {
        return descricao;
    }
}
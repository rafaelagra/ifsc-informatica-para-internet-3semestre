//coloquei meu enum do pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

//criei o enum com os tipos de combustível que o motor de um modelo pode usar
public enum ETipoCombustivel {
    //declarei as constantes do diagrama, cada um com sua descrição
    GASOLINA("Gasolina"), ETANOL("Etanol"), FLEX("Flex"), DIESEL("Diesel"), GNV("GNV"), OUTRO("Outro");

    //guardei a descrição legível de cada tipo de combustível
    private String descricao;

    //usei um construtor privado para inicializar a descrição de cada constante
    private ETipoCombustivel(String descricao) {
        this.descricao = descricao;
    }

    //disponibilizei a descrição por meio desse getter
    public String getDescricao () {
        return descricao;
    }
}

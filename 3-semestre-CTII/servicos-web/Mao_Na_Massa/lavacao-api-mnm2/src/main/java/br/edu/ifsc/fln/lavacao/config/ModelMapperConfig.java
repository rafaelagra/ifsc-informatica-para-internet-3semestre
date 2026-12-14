// Pacote de configurações gerais da aplicação
package br.edu.ifsc.fln.lavacao.config;

// A biblioteca que copia dados entre objetos
import org.modelmapper.ModelMapper;
// Estratégias de "casamento" de nomes de atributos
import org.modelmapper.convention.MatchingStrategies;
// @Bean = "este método fabrica um objeto que o Spring vai guardar e emprestar"
import org.springframework.context.annotation.Bean;
// @Configuration = "esta classe contém fábricas de objetos (@Bean)"
import org.springframework.context.annotation.Configuration;

// Classe de configuração lida pelo Spring na inicialização
@Configuration
public class ModelMapperConfig {

    // Cria UM ModelMapper para a aplicação inteira. Qualquer service que pedir
    // um ModelMapper no construtor recebe este mesmo objeto (injeção de dependência).
    @Bean
    public ModelMapper modelMapper() {
        // Cria o objeto
        ModelMapper modelMapper = new ModelMapper();
        // STRICT = só copia quando os nomes casam EXATAMENTE (id -> id, marca.nome -> marca.nome).
        // Sem isso, o modo padrão é "esperto demais" e pode, por exemplo, copiar o
        // marca.id do DTO para o id do próprio Modelo, causando erros difíceis de achar.
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        // Entrega o objeto pronto para o Spring guardar
        return modelMapper;
    }
}

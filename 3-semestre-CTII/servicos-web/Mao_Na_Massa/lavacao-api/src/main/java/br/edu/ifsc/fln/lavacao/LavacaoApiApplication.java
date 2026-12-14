//declarei o pacote base do meu projeto
package br.edu.ifsc.fln.lavacao;

// Importei a classe que sabe dar a partida em uma aplicação Spring Boot
import org.springframework.boot.SpringApplication;
// Importei a anotação que transforma minha classe no ponto de entrada do Spring Boot
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Usei @SpringBootApplication para ligar a configuração automática do Spring
// e para ele varrer este pacote e os subpacotes atrás dos meus controllers, repositórios e entidades
@SpringBootApplication
public class LavacaoApiApplication {

    // Este é o método main, por onde o Java começa a executar o meu programa
    public static void main(String[] args) {
        // Chamei o run para subir o Tomcat embutido, conectar no H2 e registrar os meus endpoints
        SpringApplication.run(LavacaoApiApplication.class, args);
    }
}
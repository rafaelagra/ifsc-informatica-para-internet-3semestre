// Pacote de segurança (mesma organização do e-book)
package br.edu.ifsc.fln.lavacao.security;

// Anotações de configuração
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// Verbos HTTP (GET, POST...)
import org.springframework.http.HttpMethod;
// Ferramenta para montar as regras de segurança
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// Configuração padrão (usada no httpBasic)
import org.springframework.security.config.Customizer;
// Política de sessão
import org.springframework.security.config.http.SessionCreationPolicy;
// Usuários
import org.springframework.security.core.userdetails.User;
// Criptografia de senhas
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
// Usuários guardados em memória
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
// A "corrente de filtros" que toda requisição atravessa
import org.springframework.security.web.SecurityFilterChain;

// Analogia: esta classe é o PORTEIRO da lavação.
// Ele confere quem é você (AUTENTICAÇÃO: usuário e senha) e
// o que você pode fazer lá dentro (AUTORIZAÇÃO: papel USER ou ADMIN).
@Configuration
public class SecurityConfig {

    // Define as regras de acesso de cada endereço
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // CSRF protege formulários de sites com sessão/cookie. Esta API não usa sessão
            // (é stateless) e o console do H2 não funciona com CSRF ligado, então desligamos.
            .csrf(csrf -> csrf.disable())
            // O console do H2 é montado em "frames" (janelas dentro da página).
            // sameOrigin permite frames vindos do próprio servidor.
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            // Regras de autorização, lidas DE CIMA PARA BAIXO: a primeira que casar vence
            .authorizeHttpRequests(auth -> auth
                // Documentação Swagger e console do H2: liberados para todos (sem login)
                .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                .requestMatchers("/h2-console/**").permitAll()
                // Consultas (GET): qualquer usuário logado, seja USER ou ADMIN
                .requestMatchers(HttpMethod.GET, "/**").hasAnyRole("USER", "ADMIN")
                // Todo o resto (POST, PUT, DELETE): somente ADMIN
                .anyRequest().hasRole("ADMIN"))
            // Autenticação HTTP Basic: usuário e senha vão no cabeçalho Authorization de cada requisição
            .httpBasic(Customizer.withDefaults())
            // STATELESS: o servidor não guarda sessão; cada requisição se identifica sozinha
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        // Constrói e entrega a corrente de filtros
        return http.build();
    }

    // Cadastra os usuários da API em memória (mesmos usuários do e-book)
    @Bean
    public InMemoryUserDetailsManager userDetailsService(PasswordEncoder passwordEncoder) {
        // Cria o gerenciador com dois usuários
        return new InMemoryUserDetailsManager(
            // Administrador: pode consultar, cadastrar, alterar e excluir
            User.withUsername("admin")
                // A senha é guardada CRIPTOGRAFADA, nunca em texto puro
                .password(passwordEncoder.encode("admin123"))
                // Papel ADMIN (o Spring guarda internamente como "ROLE_ADMIN")
                .roles("ADMIN")
                .build(),
            // Usuário comum (ex.: atendente): só pode consultar
            User.withUsername("user")
                .password(passwordEncoder.encode("user123"))
                .roles("USER")
                .build());
    }

    // Define o algoritmo de criptografia das senhas
    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt: transforma "admin123" num código embaralhado e impossível de desfazer
        return new BCryptPasswordEncoder();
    }
}

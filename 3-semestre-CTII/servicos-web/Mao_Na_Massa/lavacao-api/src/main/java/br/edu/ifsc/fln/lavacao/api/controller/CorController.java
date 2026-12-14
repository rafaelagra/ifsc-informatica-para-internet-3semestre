// coloquei o controller de cores no pacote api.controller
package br.edu.ifsc.fln.lavacao.api.controller;

// Importei List e Optional para as buscas
import java.util.List;
import java.util.Optional;

// Importei as classes de resposta e as anotações do Spring Web
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Importei a entidade Cor e o seu repositório
import br.edu.ifsc.fln.lavacao.model.domain.Cor;
import br.edu.ifsc.fln.lavacao.repository.CorRepository;

//usei @RestController para responder as requisições com JSON
@RestController
//defini /cores como prefixo dos endpoints dessa classe
@RequestMapping("/cores")

public class CorController {
    //guardei o repositório de cores que o spring vai injetar
    private final  CorRepository corRepository;

    //recebi o repositório pelo construtor (injeção de dependência)
    public CorController(CorRepository corRepository) {
        this.corRepository = corRepository;
    }

    //respondi a GET /cores devolvendo todas as cores
    @GetMapping
    public List<Cor> listar() {
        //usei o findAll para buscar todas as cores no banco
        return corRepository.findAll();
    }

    //respondi a GET /cores{id} devolvendo uma cor ou 404
    @GetMapping("/{id}")
    public ResponseEntity<Cor> pesquisar(@PathVariable Integer id) {
        //busquei a cor pelo id
        Optional<Cor> cor = corRepository.findById(id);
        //se existir devolvo 200 com a cor
        if(cor.isPresent()) {
            return ResponseEntity.ok(cor.get());
        }
        //se não existir, devolvo 404
        return ResponseEntity.notFound().build();
    }

    //respondi a POST /cores criando uma nova cor
    @PostMapping
    //devolvo 201 created quando a cor for criada
    @ResponseStatus(HttpStatus.CREATED)
    public Cor inserir(@RequestBody Cor cor) {
        //salvo a cor e devolvo o objeto com o id gerado
        return corRepository.save(cor);
    }

    // Respondi a PUT /cores/{id} atualizando uma cor existente
    @PutMapping("/{id}")
    public ResponseEntity<Cor> atualizar(@PathVariable Integer id, @RequestBody Cor cor) {
        // Se a cor não existir, devolvo 404
        if (!corRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        // Garanto que vou atualizar o registro do id informado na URL
        cor.setId(id);
        // Salvo e devolvo 200 com a cor atualizada
        return ResponseEntity.ok(corRepository.save(cor));
    }

    //respondi a DElETE /cores/{id} removendo a cor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        //se a cor não existir, devolvo 404
        if(!corRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //removo a cor pelo id
        corRepository.deleteById(id);
        //devolvo 204 sem corpo
        return ResponseEntity.noContent().build();
    }
}
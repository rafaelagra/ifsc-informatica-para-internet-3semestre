//coloquei o controller de modelos no pacote api.controller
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

// Importei a entidade Modelo e o seu repositório
import br.edu.ifsc.fln.lavacao.model.domain.Modelo;
import br.edu.ifsc.fln.lavacao.repository.ModeloRepository;

// Usei @RestController para responder às requisições com JSON
@RestController
//defini /modelos como prefixo dos endpoints dessa classe
@RequestMapping("/modelos")
public class ModeloController {
    //guardei o repositório de modelos injetado pelo spring
    private final ModeloRepository modeloRepository;

    //recebi o repositório pelo construtor
    public ModeloController(ModeloRepository modeloRepository) {
        this.modeloRepository = modeloRepository;
    }

    //respondi a GET /modelos. Cada modelo já vem com sua marca e o seu motor
    @GetMapping
    public List<Modelo> listar() {
        //uso o findAll para buscar todos os modelos no banco
        return modeloRepository.findAll();
    }

    //respondi a GET /modelos{id}. Devolvendo um modelo ou 404
    @GetMapping("/{id}")
    public ResponseEntity<Modelo> pesquisar(@PathVariable Integer id) {
        //busco o modelo pelo id
        Optional<Modelo> modelo = modeloRepository.findById(id);
        //se existir, devolvo 200 com o modelo
        if(modelo.isPresent()) {
            return ResponseEntity.ok(modelo.get());
        }
        //se não existir, devolvo 404

        return ResponseEntity.notFound().build();
    }

    //respondi a POST /modelos. No JSON eu informo a marca só pelo id
    @PostMapping
    //devolvo 201 created quando o modelo for criado
    @ResponseStatus(HttpStatus.CREATED)
    public Modelo inserir(@RequestBody Modelo modelo) {
        //salvo o modelo. O JPA grava o id da marca na coluna id_marca e o motor nas colunas embutidas
        return modeloRepository.save(modelo);
    }

    //respondi a PUT /modelos/{id} atualizando um modelo existente
    @PutMapping("/{id}")
    public ResponseEntity<Modelo> atualizar(@PathVariable Integer id, @RequestBody Modelo modelo) {
        //se o modelo não existir, devolvo 404
        if(!modeloRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //garanto que vou atualizar o registro do id da URL
        modelo.setId(id);
        //salvo e devolvo 200 com o modelo atualizado
        return ResponseEntity.ok(modeloRepository.save(modelo));
    }

    //respondi a DELETE /modelos/{id} removendo o modelo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        //se o modelo não existir, devolvo 404
        if(!modeloRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //removo o modelo pelo id
        modeloRepository.deleteById(id);
        //devolvo 204 sem corpo
        return ResponseEntity.noContent().build();
    }
}
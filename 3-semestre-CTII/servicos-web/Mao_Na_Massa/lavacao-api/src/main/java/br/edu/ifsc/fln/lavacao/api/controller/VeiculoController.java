//coloquei o controller de veículos no pacote api.controller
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

// Importei a entidade Veiculo e o seu repositório
import br.edu.ifsc.fln.lavacao.model.domain.Veiculo;
import br.edu.ifsc.fln.lavacao.repository.VeiculoRepository;

// Usei @RestController para responder às requisições com JSON
@RestController
// Defini /veiculos como prefixo dos endpoints desta classe
@RequestMapping("/veiculos")

public class VeiculoController {
    //guardei o repositório de veículos injetado pelo spring
    private final VeiculoRepository veiculoRepository;

    //recebi o repositório pelo construtor
    public VeiculoController(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    //respondi a GET/veiculos. Cada veículo vem com cor, modelo (com marca e motor) e proprietário
    @GetMapping
    public List<Veiculo> listar() {
        //usei findAll para buscar todos os veículos no banco
        return veiculoRepository.findAll();
    }

    //respondi a GET /veiculos/{id} devolvendo um veículo ou 404
    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> pesquisar(@PathVariable Integer id) {
        //busco o veículo pelo id
        Optional<Veiculo> veiculo = veiculoRepository.findById(id);
        //se existir, devolvo 200 com o veículo
        if(veiculo.isPresent()) {
            return ResponseEntity.ok(veiculo.get());
        }
        //se não existir, devolvo 404
        return ResponseEntity.notFound().build();
    }

    //respondi a POST /veiculos. No JSON eu informo cor, modelo e proprietário só pelo id
    @PostMapping
    //devolvo 201 created quando o veículo for criado
    @ResponseStatus(HttpStatus.CREATED)
    public Veiculo inserir(@RequestBody Veiculo veiculo) {
        //salvo o veículo. O JPA grava os ids nas colunas id_cor, id_modelo e id_cliente
        return veiculoRepository.save(veiculo);
    }

    //respondi a PUT /veiculos/{id} atualizando um veículo existente
    @PutMapping("/{id}")
    public ResponseEntity<Veiculo> atualizar(@PathVariable Integer id, @RequestBody Veiculo veiculo) {
        //se o veículo não existir, devolvo 404
        if(!veiculoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //garanto que vou atualizar o registro do id da url
        veiculo.setId(id);
        //salvo e devolvo 200 com o veículo atualizado
        return ResponseEntity.ok(veiculoRepository.save(veiculo));
    }

    //respondi a DELETE /veiculos/{id} removendo o veículo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id){
        //se o veículo não existir, devolvo 404
        if(!veiculoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //removi o veículo pelo id
        veiculoRepository.deleteById(id);
        //devolvo 204 sem corpo
        return ResponseEntity.noContent().build();
    }
}
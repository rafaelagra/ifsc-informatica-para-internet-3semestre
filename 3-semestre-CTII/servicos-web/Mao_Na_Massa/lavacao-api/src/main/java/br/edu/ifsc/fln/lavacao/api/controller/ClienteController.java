// Aqui eu coloco o controller de clientes no pacote api.controller
package br.edu.ifsc.fln.lavacao.api.controller;

// Importo LocalDate para preencher a data de cadastro automaticamente
import java.time.LocalDate;
// Importo List e Optional para as buscas
import java.util.List;
import java.util.Optional;

// Importo as classes de resposta e as anotações do Spring Web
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

// Importo a entidade Cliente e o seu repositório
import br.edu.ifsc.fln.lavacao.model.domain.Cliente;
import br.edu.ifsc.fln.lavacao.repository.ClienteRepository;

//usei @RestController para responder as requisições com JSON
@RestController
//defini /clientes como prefixo dos endpoints dessa classe
@RequestMapping("/clientes")

public class ClienteController {
    //guardei o repositório de clientes injetado pelo spring
    private final ClienteRepository clienteRepository;

    //recebi o repositório pelo construtor
    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    //respondi a GET /clientes devolvendo todos os clientes
    @GetMapping
    public List<Cliente> listar() {
        //usei o findAll para buscar todos os clientes no banco
        return clienteRepository.findAll();
    }

    //respondi a GET /clientes/{id} devolvendo um cliente ou 404
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> pesquisar(@PathVariable Integer id) {
        //busquei o cliente pelo id
        Optional<Cliente> cliente = clienteRepository.findById(id);
        //se existir, devolvo 200 com o cliente
        if(cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }
        //se não existir, devolvo 404
        return ResponseEntity.notFound().build();
    }
    //respondi a POST /clientes criando um novo cliente
    @PostMapping
    //devolvi 201 created quando o cliente for criado
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente inserir(@RequestBody Cliente cliente) {
        //se JSON não trouxe a data de cadastro, eu preencho com a data de hoje
        if(cliente.getDataCadastro() == null) {
            cliente.setDataCadastro(LocalDate.now());
        }
        //salvei o cliente e devolvi com o id gerado
        return clienteRepository.save(cliente);
    }

    //respondi a PUT /clientes/{id} atualizando um cliente existente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {
        //busquei o cliente atual para saber se ele existe e para aproveitar a data de cadastro dele
        Optional<Cliente> clienteAtual = clienteRepository.findById(id);
        //se não existir, devolvo 404
        if(clienteAtual.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        //se o JSON não trouxe a data de cadastro, mantenho a data original para ela
        if(cliente.getDataCadastro() == null) {
            cliente.setDataCadastro(clienteAtual.get().getDataCadastro());
        }
        //garanto que vou atualizar o registro do id da URL
        cliente.setId(id);
        //salvo e devolvo 200 com o cliente atualizado
        return ResponseEntity.ok(clienteRepository.save(cliente));
    }
    //respondi a DElEtE /clientes/{id} removendo o cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        //se o cliente não existir, devolvo 404
        if(!clienteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //removi o cliente pelo id
        clienteRepository.deleteById(id);
        //devolvi 204 sem corpo
        return ResponseEntity.noContent().build();
    }
}
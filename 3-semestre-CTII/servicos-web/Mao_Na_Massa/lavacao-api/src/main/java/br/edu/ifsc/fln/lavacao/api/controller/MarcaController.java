//coloquei o controller no pacote api.controller
package br.edu.ifsc.fln.lavacao.api.controller;

//importei List para devolver várias marcas e Optional para tratar a busca por id
import java.util.List;
import java.util.Optional;

//importei as classes de resposta HTTP do spring
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

//importei as anotações de mapeamento das requisições
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

//importei minha entidade e meu repositório
import br.edu.ifsc.fln.lavacao.model.domain.Marca;
import br.edu.ifsc.fln.lavacao.repository.MarcaRepository;

//usei @RestController para esta classe responder as requisições HTTP devolvendo JSON
@RestController
//usei @RequestMapping para definir /marcas como prefixo de todos os endpoints dessa classe
@RequestMapping("/marcas")
public class MarcaController {
    //declarei o repositório como final porque ele não vai mudar depois de injetado
    private final MarcaRepository  marcaRepository;

    //recebi o repositório pelo construtor. o spring injeta a instância sem eu precisar de @Autowired
    public MarcaController(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    //usei @GetMapping sem caminho para responder a GET /marcas
    @GetMapping
    public List<Marca> listar() {
        //devolvi todas as marcas com o findAll fornecido pelo spring Data JPA
        return marcaRepository.findAll();
    }

    //usei @GetMapping("/{id}") para responder a GET /marcas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Marca> pesquisar(@PathVariable Integer id) {
        //busquei a marca pelo id. o Optional pode estar vazio se ela não existir
        Optional<Marca> marca = marcaRepository.findById(id);
        //se encontrei, devolvo 200 OK com a marca no corpo da resposta
        if(marca.isPresent()) {
            return ResponseEntity.ok(marca.get());
        }
        //se não encontrei, devolvo 404 not found
        return ResponseEntity.notFound().build();
    }

    //usei @PostMapping para responder a POST /marcas
    @PostMapping
    //usei @ResponseStatus(HttpStatus.CREATED) para devolver o código 201 quando a marca for criada
    @ResponseStatus(HttpStatus.CREATED)
    public Marca inserir(@RequestBody Marca marca) {
        //salvei a marca recebida no corpo da requisição. o save faz o insert e devolve a marca com o id gerado
        return marcaRepository.save(marca);
    }

    //usei @PutMapping("/{id}") para responder a PUT /marcas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Marca> atualizar(@PathVariable Integer id, @RequestBody Marca marca) {
        //primeiro confiro se a marca existe. se não existir, devolvo 404
        if(!marcaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //coloquei o id da URL no objeto para o save fazer update, e não um novo insert
        marca.setId(id);
        //salvo as alterações no banco
        Marca marcaAtualizada = marcaRepository.save(marca);
        //devolvo 200 OK com a marca atualizada
        return ResponseEntity.ok(marcaAtualizada);
    }

    //usei @deleteMapping("/{id}) para responder a DELETE /marcas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        //confiro se a marca existe antes de tentar remover
        if(!marcaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        //removo a marca pelo id
        marcaRepository.deleteById(id);
        //devolvo 204 no content: deu certo, mas não há corpo na resposta
        return ResponseEntity.noContent().build();
    }
}

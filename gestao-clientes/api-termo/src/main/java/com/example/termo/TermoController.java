
package com.example.termo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/termos")
@CrossOrigin
public class TermoController {

    private final TermoRepository repo;

    public TermoController(TermoRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public List<TermoUso> listar(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public TermoUso buscarPorId(@PathVariable String id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Termo não encontrado"));
    }

    @PostMapping
    public TermoUso salvar(@RequestBody TermoUso t){
        return repo.save(t);
    }
}

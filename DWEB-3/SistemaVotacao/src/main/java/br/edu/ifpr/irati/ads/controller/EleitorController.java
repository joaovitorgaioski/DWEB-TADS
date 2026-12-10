package br.edu.ifpr.irati.ads.controller;

import br.edu.ifpr.irati.ads.data.dto.EleitorDTO;
import br.edu.ifpr.irati.ads.service.EleitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eleitores")
public class EleitorController {

    private final EleitorService eleitorService;

    @Autowired
    public EleitorController(EleitorService eleitorService) {
        this.eleitorService = eleitorService;
    }

    @GetMapping
    public ResponseEntity<List<EleitorDTO>> listarTodos() {
        return ResponseEntity.ok(eleitorService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EleitorDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(eleitorService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EleitorDTO> criar(@RequestBody EleitorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eleitorService.criar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EleitorDTO> atualizar(@PathVariable Integer id, @RequestBody EleitorDTO dto) {
        return ResponseEntity.ok(eleitorService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        eleitorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

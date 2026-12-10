package br.edu.ifpr.irati.ads.controller;

import br.edu.ifpr.irati.ads.data.dto.CandidatoDTO;
import br.edu.ifpr.irati.ads.service.CandidatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidatos")
public class CandidatoController {

    private final CandidatoService candidatoService;

    @Autowired
    public CandidatoController(CandidatoService candidatoService) {
        this.candidatoService = candidatoService;
    }

    @GetMapping
    public ResponseEntity<List<CandidatoDTO>> listarTodos() {
        return ResponseEntity.ok(candidatoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidatoDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(candidatoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<CandidatoDTO> criar(@RequestBody CandidatoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(candidatoService.criar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CandidatoDTO> atualizar(@PathVariable Integer id, @RequestBody CandidatoDTO dto) {
        return ResponseEntity.ok(candidatoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        candidatoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

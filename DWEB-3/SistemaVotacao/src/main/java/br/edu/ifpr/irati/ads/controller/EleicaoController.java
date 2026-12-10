package br.edu.ifpr.irati.ads.controller;

import br.edu.ifpr.irati.ads.data.dto.ApuracaoDTO;
import br.edu.ifpr.irati.ads.data.dto.EleicaoDTO;
import br.edu.ifpr.irati.ads.service.ApuracaoService;
import br.edu.ifpr.irati.ads.service.EleicaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eleicao")
public class EleicaoController {

    private final EleicaoService eleicaoService;
    private final ApuracaoService apuracaoService;

    @Autowired
    public EleicaoController(EleicaoService eleicaoService, ApuracaoService apuracaoService) {
        this.eleicaoService = eleicaoService;
        this.apuracaoService = apuracaoService;
    }

    @GetMapping
    public ResponseEntity<List<EleicaoDTO>> listarTodos() {
        return ResponseEntity.ok(eleicaoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EleicaoDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(eleicaoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EleicaoDTO> criar(@RequestBody EleicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eleicaoService.criar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EleicaoDTO> atualizar(@PathVariable Integer id, @RequestBody EleicaoDTO dto) {
        return ResponseEntity.ok(eleicaoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        eleicaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/apuracao")
    public ResponseEntity<ApuracaoDTO> apuracao(@PathVariable Integer id) {
        return ResponseEntity.ok(apuracaoService.apurar(id));
    }
}

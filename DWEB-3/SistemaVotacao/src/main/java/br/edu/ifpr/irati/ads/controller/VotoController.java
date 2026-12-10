package br.edu.ifpr.irati.ads.controller;

import br.edu.ifpr.irati.ads.data.dto.VotoDTO;
import br.edu.ifpr.irati.ads.service.VotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/votos")
public class VotoController {

    private VotoService votoService;

    @Autowired
    public VotoController(VotoService votoService) {
        this.votoService = votoService;
    }

    @PostMapping
    public ResponseEntity<Void> votar(@RequestBody VotoDTO votoDTO) {
        votoService.registrarVoto(votoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

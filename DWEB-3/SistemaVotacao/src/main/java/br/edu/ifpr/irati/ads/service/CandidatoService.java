package br.edu.ifpr.irati.ads.service;

import br.edu.ifpr.irati.ads.data.dto.CandidatoDTO;
import br.edu.ifpr.irati.ads.data.entity.Candidato;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.repository.CandidatoRepository;
import br.edu.ifpr.irati.ads.repository.EleicaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CandidatoService {

    private final CandidatoRepository candidatoRepository;
    private final EleicaoRepository eleicaoRepository;

    @Autowired
    public CandidatoService(CandidatoRepository candidatoRepository, EleicaoRepository eleicaoRepository) {
        this.candidatoRepository = candidatoRepository;
        this.eleicaoRepository = eleicaoRepository;
    }

    public List<CandidatoDTO> listarTodos() {
        return candidatoRepository.findAll()
                .stream()
                .map(CandidatoDTO::fromEntity)
                .toList();
    }

    public CandidatoDTO buscarPorId(Integer id) {
        return CandidatoDTO.fromEntity(buscarCandidato(id));
    }

    public CandidatoDTO criar(CandidatoDTO dto) {
        Candidato candidato = new Candidato();
        preencherDados(candidato, dto);

        // Dados do candidato não persistidos até esse ponto
        if (candidatoRepository.existsByNumeroAndEleicao(candidato.getNumero(), candidato.getEleicao()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Número já utilizado nesta eleição");

        return CandidatoDTO.fromEntity(candidatoRepository.save(candidato));
    }

    public CandidatoDTO atualizar(Integer id, CandidatoDTO dto) {
        Candidato candidato = buscarCandidato(id);
        preencherDados(candidato, dto);

        return CandidatoDTO.fromEntity(candidatoRepository.save(candidato));
    }

    public void deletar(Integer id) {
        Candidato candidato = buscarCandidato(id);
        candidatoRepository.delete(candidato);
    }

    private void preencherDados(Candidato candidato, CandidatoDTO dto) {
        Eleicao eleicao = eleicaoRepository.findById(dto.eleicaoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Eleição não encontrada"));

        candidato.setNome(dto.nome());
        candidato.setNumero(dto.numero());
        candidato.setEleicao(eleicao);
    }

    private Candidato buscarCandidato(Integer id) {
        return candidatoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidato não encontrado"));
    }
}

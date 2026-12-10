package br.edu.ifpr.irati.ads.service;

import br.edu.ifpr.irati.ads.data.dto.ApuracaoDTO;
import br.edu.ifpr.irati.ads.data.dto.CandidatoApuracaoDTO;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.enums.StatusEleicao;
import br.edu.ifpr.irati.ads.data.enums.TipoVoto;
import br.edu.ifpr.irati.ads.repository.CandidatoRepository;
import br.edu.ifpr.irati.ads.repository.EleicaoRepository;
import br.edu.ifpr.irati.ads.repository.EleitorRepository;
import br.edu.ifpr.irati.ads.repository.VotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ApuracaoService {

    private final CandidatoRepository candidatoRepository;
    private final EleicaoRepository eleicaoRepository;
    private final EleitorRepository eleitorRepository;
    private final VotoRepository votoRepository;

    @Autowired
    public ApuracaoService(CandidatoRepository candidatoRepository, EleicaoRepository eleicaoRepository, EleitorRepository eleitorRepository, VotoRepository votoRepository) {
        this.candidatoRepository = candidatoRepository;
        this.eleicaoRepository = eleicaoRepository;
        this.eleitorRepository = eleitorRepository;
        this.votoRepository = votoRepository;
    }

    public ApuracaoDTO apurar(Integer eleicaoId) {
        Eleicao eleicao = eleicaoRepository.findById(eleicaoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Eleição não encontrada"));

        if (eleicao.getStatusEleicao() != StatusEleicao.ENCERRADA) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Eleição ainda em andamento");
        }

        long totalAptos = eleitorRepository.countByEleicao(eleicao);
        long abstencoes = eleitorRepository.countByEleicaoAndJaVotouFalse(eleicao);
        long totalBrancos = votoRepository.countByEleicaoAndTipoVoto(eleicao, TipoVoto.BRANCO);
        long totalNulos = votoRepository.countByEleicaoAndTipoVoto(eleicao, TipoVoto.NULO);
        long totalVotos = votoRepository.countByEleicao(eleicao);

        double percentualAbstencoes = calcularPercentual(abstencoes, totalAptos);
        double percentualBrancos = calcularPercentual(totalBrancos, totalVotos);
        double percentualNulos = calcularPercentual(totalNulos, totalVotos);

        List<CandidatoApuracaoDTO> candidatosApurados = candidatoRepository.findByEleicao(eleicao)
                .stream()
                .map(candidato -> {
                    long votosCandidato = votoRepository.countByEleicaoAndCandidato(eleicao, candidato);
                    double percentual = calcularPercentual(votosCandidato, totalVotos);
                    return new CandidatoApuracaoDTO(
                            candidato.getNome(),
                            candidato.getNumero(),
                            votosCandidato,
                            percentual
                    );
                })
                .toList();

        return new ApuracaoDTO(
                eleicao.getId(),
                eleicao.getTitulo(),
                totalVotos,
                percentualNulos,
                percentualBrancos,
                percentualAbstencoes,
                candidatosApurados
        );
    }

    private double calcularPercentual(long parte, long total) {
        if (total == 0) {
            return 0.0;
        }
        double percentual = (parte * 100.0) / total;
        return Math.round(percentual * 100.0) / 100.0;
    }
}

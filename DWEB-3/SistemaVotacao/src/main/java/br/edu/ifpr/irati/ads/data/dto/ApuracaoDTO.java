package br.edu.ifpr.irati.ads.data.dto;

import java.util.List;

public record ApuracaoDTO(
        Integer eleicaoId,
        String tituloEleicao,
        long totalAptos,
        long totalVotos,
        long totalNulos,
        long totalBrancos,
        long totalAbstencoes,
        double percentualNulos,
        double percentualBrancos,
        double percentualAbstencoes,
        List<CandidatoApuracaoDTO> candidatos
) {
}

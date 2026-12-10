package br.edu.ifpr.irati.ads.data.dto;

public record CandidatoApuracaoDTO(
        String nome,
        Integer numero,
        long votos,
        double percentual
) {
}

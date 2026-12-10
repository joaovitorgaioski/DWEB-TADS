package br.edu.ifpr.irati.ads.data.dto;

import br.edu.ifpr.irati.ads.data.entity.Candidato;

public record CandidatoDTO(
        Integer id,
        String nome,
        Integer numero,
        Integer eleicaoId
) {
    public static CandidatoDTO fromEntity(Candidato candidato) {
        return new CandidatoDTO(
                candidato.getId(),
                candidato.getNome(),
                candidato.getNumero(),
                candidato.getEleicao() != null ? candidato.getEleicao().getId() : null
        );
    }
}

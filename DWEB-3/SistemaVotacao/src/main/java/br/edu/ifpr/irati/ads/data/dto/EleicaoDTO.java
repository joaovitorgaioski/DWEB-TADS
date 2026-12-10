package br.edu.ifpr.irati.ads.data.dto;

import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.enums.StatusEleicao;

import java.time.LocalDateTime;

public record EleicaoDTO(
        Integer id,
        String titulo,
        StatusEleicao statusEleicao,
        LocalDateTime inicio,
        LocalDateTime fim
) {
    public static EleicaoDTO fromEntity(Eleicao eleicao) {
        return new EleicaoDTO(
                eleicao.getId(),
                eleicao.getTitulo(),
                eleicao.getStatusEleicao(),
                eleicao.getInicio(),
                eleicao.getFim()
        );
    }
}

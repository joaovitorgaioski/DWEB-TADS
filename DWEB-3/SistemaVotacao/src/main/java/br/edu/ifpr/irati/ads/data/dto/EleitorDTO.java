package br.edu.ifpr.irati.ads.data.dto;

import br.edu.ifpr.irati.ads.data.entity.Eleitor;
import br.edu.ifpr.irati.ads.data.enums.CategoriaEleitor;

import java.time.LocalDate;
import java.util.UUID;

public record EleitorDTO(
        Integer id,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        CategoriaEleitor categoriaEleitor,
        UUID chaveVotacao,
        Boolean jaVotou,
        Integer eleicaoId
) {
    public static EleitorDTO fromEntity(Eleitor eleitor) {
        return new EleitorDTO(
                eleitor.getId(),
                eleitor.getNome(),
                eleitor.getCpf(),
                eleitor.getDataNascimento(),
                eleitor.getCategoriaEleitor(),
                eleitor.getChaveVotacao(),
                eleitor.getJaVotou() != null ? eleitor.getJaVotou() : false,
                eleitor.getEleicao() != null ? eleitor.getEleicao().getId() : null
        );
    }
}

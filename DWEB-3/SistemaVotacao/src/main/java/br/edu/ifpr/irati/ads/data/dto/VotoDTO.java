package br.edu.ifpr.irati.ads.data.dto;

import br.edu.ifpr.irati.ads.data.enums.TipoVoto;

import java.time.LocalDate;
import java.util.UUID;

public record VotoDTO(
        UUID chaveVotacao,
        String cpf,
        LocalDate dataNascimento,
        TipoVoto tipoVoto,
        Integer numeroCandidato
) {
}

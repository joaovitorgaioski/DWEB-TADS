package br.edu.ifpr.irati.ads.repository;

import br.edu.ifpr.irati.ads.data.entity.Candidato;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.entity.Voto;
import br.edu.ifpr.irati.ads.data.enums.TipoVoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VotoRepository extends JpaRepository<Voto, Integer> {
    long countByEleicao(Eleicao eleicao);

    long countByEleicaoAndTipoVoto(Eleicao eleicao, TipoVoto tipoVoto);

    long countByEleicaoAndCandidato(Eleicao eleicao, Candidato candidato);
}

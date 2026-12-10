package br.edu.ifpr.irati.ads.repository;

import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.entity.Eleitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EleitorRepository extends JpaRepository<Eleitor, Integer> {
    Optional<Eleitor> findByChaveVotacao(UUID chaveVotacao);

    long countByEleicao(Eleicao eleicao);

    long countByEleicaoAndJaVotouFalse(Eleicao eleicao);
}

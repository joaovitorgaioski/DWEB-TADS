package br.edu.ifpr.irati.ads.repository;

import br.edu.ifpr.irati.ads.data.entity.Candidato;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CandidatoRepository extends JpaRepository<Candidato, Integer> {
    Optional<Candidato> findByNumeroAndEleicao(Integer numero, Eleicao eleicao);

    boolean existsByNumeroAndEleicao(Integer numero, Eleicao eleicao);

    List<Candidato> findByEleicao(Eleicao eleicao);
}

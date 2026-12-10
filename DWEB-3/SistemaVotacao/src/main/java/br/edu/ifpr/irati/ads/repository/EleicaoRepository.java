package br.edu.ifpr.irati.ads.repository;

import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EleicaoRepository extends JpaRepository<Eleicao, Integer> {
}

package br.edu.ifpr.irati.ads.service;

import br.edu.ifpr.irati.ads.data.dto.EleicaoDTO;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.enums.StatusEleicao;
import br.edu.ifpr.irati.ads.repository.EleicaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EleicaoService {

    private final EleicaoRepository eleicaoRepository;

    @Autowired
    public EleicaoService(EleicaoRepository eleicaoRepository) {
        this.eleicaoRepository = eleicaoRepository;
    }

    public List<EleicaoDTO> listarTodos() {
        return eleicaoRepository.findAll()
                .stream()
                .map(EleicaoDTO::fromEntity)
                .toList();
    }

    public EleicaoDTO buscarPorId(Integer id) {
        return EleicaoDTO.fromEntity(buscarEleicao(id));
    }

    public EleicaoDTO criar(EleicaoDTO dto) {
        Eleicao eleicao = new Eleicao();

        eleicao.setTitulo(dto.titulo());
        eleicao.setStatusEleicao(dto.statusEleicao() != null ? dto.statusEleicao() : StatusEleicao.CADASTRADA);
        eleicao.setInicio(dto.inicio());
        eleicao.setFim(dto.fim());

        return EleicaoDTO.fromEntity(eleicaoRepository.save(eleicao));
    }

    public EleicaoDTO atualizar(Integer id, EleicaoDTO dto) {
        Eleicao eleicao = buscarEleicao(id);

        eleicao.setTitulo(dto.titulo());
        if (dto.statusEleicao() != null) eleicao.setStatusEleicao(dto.statusEleicao());
        eleicao.setInicio(dto.inicio());
        eleicao.setFim(dto.fim());

        return EleicaoDTO.fromEntity(eleicaoRepository.save(eleicao));
    }

    public void deletar(Integer id) {
        Eleicao eleicao = buscarEleicao(id);
        eleicaoRepository.delete(eleicao);
    }

    private Eleicao buscarEleicao(Integer id) {
        return eleicaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Eleição não encontrada"));
    }
}

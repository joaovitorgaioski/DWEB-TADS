package br.edu.ifpr.irati.ads.service;

import br.edu.ifpr.irati.ads.data.dto.EleitorDTO;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.entity.Eleitor;
import br.edu.ifpr.irati.ads.repository.EleicaoRepository;
import br.edu.ifpr.irati.ads.repository.EleitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class EleitorService {

    private final EleitorRepository eleitorRepository;
    private final EleicaoRepository eleicaoRepository;

    @Autowired
    public EleitorService(EleitorRepository eleitorRepository, EleicaoRepository eleicaoRepository) {
        this.eleitorRepository = eleitorRepository;
        this.eleicaoRepository = eleicaoRepository;
    }

    public List<EleitorDTO> listarTodos() {
        return eleitorRepository.findAll()
                .stream()
                .map(EleitorDTO::fromEntity)
                .toList();
    }

    public EleitorDTO buscarPorId(Integer id) {
        return EleitorDTO.fromEntity(buscarEleitor(id));
    }

    public EleitorDTO criar(EleitorDTO dto) {
        Eleitor eleitor = new Eleitor();

        preencherDados(eleitor, dto);
        eleitor.setChaveVotacao(UUID.randomUUID());
        eleitor.setJaVotou(false);

        return EleitorDTO.fromEntity(eleitorRepository.save(eleitor));
    }

    public EleitorDTO atualizar(Integer id, EleitorDTO dto) {
        Eleitor eleitor = buscarEleitor(id);
        preencherDados(eleitor, dto);

        return EleitorDTO.fromEntity(eleitorRepository.save(eleitor));
    }

    public void deletar(Integer id) {
        Eleitor eleitor = buscarEleitor(id);
        eleitorRepository.delete(eleitor);
    }

    private void preencherDados(Eleitor eleitor, EleitorDTO dto) {
        Eleicao eleicao = eleicaoRepository.findById(dto.eleicaoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Eleição não encontrada"));

        eleitor.setNome(dto.nome());
        eleitor.setCpf(dto.cpf());
        eleitor.setDataNascimento(dto.dataNascimento());
        eleitor.setCategoriaEleitor(dto.categoriaEleitor());
        eleitor.setEleicao(eleicao);
    }

    private Eleitor buscarEleitor(Integer id) {
        return eleitorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Eleitor não encontrado"));
    }
}

package br.edu.ifpr.irati.ads.service;

import br.edu.ifpr.irati.ads.data.dto.VotoDTO;
import br.edu.ifpr.irati.ads.data.entity.Candidato;
import br.edu.ifpr.irati.ads.data.entity.Eleicao;
import br.edu.ifpr.irati.ads.data.entity.Eleitor;
import br.edu.ifpr.irati.ads.data.entity.Voto;
import br.edu.ifpr.irati.ads.data.enums.StatusEleicao;
import br.edu.ifpr.irati.ads.data.enums.TipoVoto;
import br.edu.ifpr.irati.ads.repository.CandidatoRepository;
import br.edu.ifpr.irati.ads.repository.EleitorRepository;
import br.edu.ifpr.irati.ads.repository.VotoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class VotoService {

    private EleitorRepository eleitorRepository;
    private CandidatoRepository candidatoRepository;
    private VotoRepository votoRepository;

    @Autowired
    public VotoService(EleitorRepository eleitorRepository, CandidatoRepository candidatoRepository, VotoRepository votoRepository) {
        this.eleitorRepository = eleitorRepository;
        this.candidatoRepository = candidatoRepository;
        this.votoRepository = votoRepository;
    }

    @Transactional
    public void registrarVoto(VotoDTO votoDTO) {
        if (votoDTO.tipoVoto() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo de voto não informado");

        Eleitor eleitor = eleitorRepository.findByChaveVotacao(votoDTO.chaveVotacao())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Eleitor não encontrado"));

        Eleicao eleicao = eleitor.getEleicao();
        LocalDateTime agora = LocalDateTime.now();

        if (!eleicao.getStatusEleicao().equals(StatusEleicao.ABERTA))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Eleição não esta aberta");

        if (agora.isBefore(eleicao.getInicio()) || agora.isAfter(eleicao.getFim()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fora do período de votação");

        if (!eleitor.getCpf().equals(votoDTO.cpf()) || !eleitor.getDataNascimento().equals(votoDTO.dataNascimento()))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Dados do eleitor não conferem");

        if (eleitor.getJaVotou() == true)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Eleitor já votou");

        Voto voto = new Voto();
        voto.setEleicao(eleicao);
        voto.setTipoVoto(votoDTO.tipoVoto());

        if (votoDTO.tipoVoto() == TipoVoto.CANDIDATO) {
            if (votoDTO.numeroCandidato() == null)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Número de candidato não informado");

            Candidato candidato = candidatoRepository.findByNumeroAndEleicao(votoDTO.numeroCandidato(), eleicao)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidato não encontrado"));
            voto.setCandidato(candidato);
        }
        eleitor.setJaVotou(true);

        votoRepository.save(voto);
        eleitorRepository.save(eleitor);
    }
}

package br.edu.ifpr.irati.ads.data.entity;

import br.edu.ifpr.irati.ads.data.enums.TipoVoto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbvoto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Eleicao eleicao;

    @ManyToOne
    private Candidato candidato;

    @Enumerated(EnumType.STRING)
    private TipoVoto tipoVoto;
}

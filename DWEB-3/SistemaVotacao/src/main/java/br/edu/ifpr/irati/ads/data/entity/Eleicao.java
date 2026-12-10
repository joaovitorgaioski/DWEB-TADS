package br.edu.ifpr.irati.ads.data.entity;

import br.edu.ifpr.irati.ads.data.enums.StatusEleicao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tbeleicao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Eleicao {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column
    private String titulo;

    @Enumerated(EnumType.STRING)
    private StatusEleicao statusEleicao;

    @Column
    private LocalDateTime inicio;

    @Column
    private LocalDateTime fim;

    @OneToMany(mappedBy = "eleicao")
    private List<Candidato> candidatos;
}

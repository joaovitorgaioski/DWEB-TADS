package br.edu.ifpr.irati.ads.data.entity;

import br.edu.ifpr.irati.ads.data.enums.CategoriaEleitor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "tbeleitor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Eleitor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column
    private String nome;

    @Column(unique = true)
    private String cpf;

    @Column
    private LocalDate dataNascimento;

    @Enumerated(EnumType.STRING)
    private CategoriaEleitor categoriaEleitor;

    @Column(unique = true)
    private UUID chaveVotacao;

    @Column
    private Boolean jaVotou;

    @ManyToOne
    private Eleicao eleicao;
}

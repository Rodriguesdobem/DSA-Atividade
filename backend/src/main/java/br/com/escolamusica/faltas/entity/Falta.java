package br.com.escolamusica.faltas.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
    name = "faltas",
    uniqueConstraints = @UniqueConstraint(columnNames = {"aluno_id", "turma_id", "data_aula"})
)
public class Falta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Aluno aluno;

    @ManyToOne(optional = false)
    private Turma turma;

    @ManyToOne(optional = false)
    private Professor professor;

    @Column(name = "data_aula", nullable = false)
    private LocalDate dataAula;

    @Column(length = 255)
    private String observacao;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }
    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }
    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }
    public LocalDate getDataAula() { return dataAula; }
    public void setDataAula(LocalDate dataAula) { this.dataAula = dataAula; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}

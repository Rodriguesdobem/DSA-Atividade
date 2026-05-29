package br.com.escolamusica.faltas.service;

import br.com.escolamusica.faltas.dto.*;
import br.com.escolamusica.faltas.entity.Falta;
import br.com.escolamusica.faltas.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FaltaService {
    private static final double LIMITE_FALTAS = 25.0;

    private final FaltaRepository faltaRepository;
    private final AlunoRepository alunoRepository;
    private final TurmaRepository turmaRepository;
    private final ProfessorRepository professorRepository;

    public FaltaService(
        FaltaRepository faltaRepository,
        AlunoRepository alunoRepository,
        TurmaRepository turmaRepository,
        ProfessorRepository professorRepository
    ) {
        this.faltaRepository = faltaRepository;
        this.alunoRepository = alunoRepository;
        this.turmaRepository = turmaRepository;
        this.professorRepository = professorRepository;
    }

    public FaltaResponse registrar(FaltaRequest request) {
        if (faltaRepository.existsByAlunoIdAndTurmaIdAndDataAula(request.alunoId(), request.turmaId(), request.dataAula())) {
            throw new IllegalArgumentException("Falta ja registrada para este aluno nesta data");
        }

        Falta falta = new Falta();
        falta.setAluno(alunoRepository.findById(request.alunoId())
            .orElseThrow(() -> new IllegalArgumentException("Aluno nao encontrado")));
        falta.setTurma(turmaRepository.findById(request.turmaId())
            .orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada")));
        falta.setProfessor(professorRepository.findById(request.professorId())
            .orElseThrow(() -> new IllegalArgumentException("Professor nao encontrado")));
        falta.setDataAula(request.dataAula());
        falta.setObservacao(request.observacao());

        return toResponse(faltaRepository.save(falta));
    }

    public List<FaltaResponse> listarPorAluno(Long alunoId) {
        return faltaRepository.findByAlunoId(alunoId).stream().map(this::toResponse).toList();
    }

    public List<ResumoAlunoFaltas> resumoPorTurma(Long turmaId) {
        var turma = turmaRepository.findById(turmaId)
            .orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada"));

        return turma.getAlunos().stream().map(aluno -> {
            long totalFaltas = faltaRepository.countByAlunoIdAndTurmaId(aluno.getId(), turma.getId());
            double percentual = turma.getTotalAulasPrevistas() == 0
                ? 0
                : (totalFaltas * 100.0) / turma.getTotalAulasPrevistas();

            return new ResumoAlunoFaltas(
                aluno.getId(),
                aluno.getNome(),
                turma.getId(),
                turma.getNome(),
                totalFaltas,
                turma.getTotalAulasPrevistas(),
                Math.round(percentual * 100.0) / 100.0,
                percentual >= LIMITE_FALTAS
            );
        }).toList();
    }

    private FaltaResponse toResponse(Falta falta) {
        return new FaltaResponse(
            falta.getId(),
            falta.getAluno().getNome(),
            falta.getTurma().getNome(),
            falta.getProfessor().getNome(),
            falta.getDataAula(),
            falta.getObservacao()
        );
    }
}


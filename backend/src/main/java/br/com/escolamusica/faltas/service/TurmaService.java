package br.com.escolamusica.faltas.service;

import br.com.escolamusica.faltas.dto.TurmaRequest;
import br.com.escolamusica.faltas.dto.TurmaResponse;
import br.com.escolamusica.faltas.entity.Aluno;
import br.com.escolamusica.faltas.entity.Turma;
import br.com.escolamusica.faltas.repository.*;
import java.util.HashSet;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TurmaService {
    private final TurmaRepository turmaRepository;
    private final InstrumentoRepository instrumentoRepository;
    private final ProfessorRepository professorRepository;
    private final AlunoRepository alunoRepository;

    public TurmaService(
        TurmaRepository turmaRepository,
        InstrumentoRepository instrumentoRepository,
        ProfessorRepository professorRepository,
        AlunoRepository alunoRepository
    ) {
        this.turmaRepository = turmaRepository;
        this.instrumentoRepository = instrumentoRepository;
        this.professorRepository = professorRepository;
        this.alunoRepository = alunoRepository;
    }

    public List<TurmaResponse> listar() {
        return turmaRepository.findAll().stream().map(this::toResponse).toList();
    }

    public Turma buscarEntidade(Long id) {
        return turmaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada"));
    }

    public TurmaResponse criar(TurmaRequest request) {
        Turma turma = new Turma();
        turma.setNome(request.nome());
        turma.setInstrumento(instrumentoRepository.findById(request.instrumentoId())
            .orElseThrow(() -> new IllegalArgumentException("Instrumento nao encontrado")));
        turma.setProfessor(professorRepository.findById(request.professorId())
            .orElseThrow(() -> new IllegalArgumentException("Professor nao encontrado")));
        turma.setTotalAulasPrevistas(request.totalAulasPrevistas() > 0 ? request.totalAulasPrevistas() : 40);

        if (request.alunoIds() != null && !request.alunoIds().isEmpty()) {
            List<Aluno> alunos = alunoRepository.findAllById(request.alunoIds());
            turma.setAlunos(new HashSet<>(alunos));
        }

        return toResponse(turmaRepository.save(turma));
    }

    private TurmaResponse toResponse(Turma turma) {
        return new TurmaResponse(
            turma.getId(),
            turma.getNome(),
            turma.getInstrumento().getNome(),
            turma.getProfessor().getNome(),
            turma.getAlunos().size(),
            turma.getTotalAulasPrevistas()
        );
    }
}


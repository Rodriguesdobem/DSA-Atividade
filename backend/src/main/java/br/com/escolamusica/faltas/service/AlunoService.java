package br.com.escolamusica.faltas.service;

import br.com.escolamusica.faltas.dto.AlunoRequest;
import br.com.escolamusica.faltas.dto.AlunoResponse;
import br.com.escolamusica.faltas.entity.Aluno;
import br.com.escolamusica.faltas.repository.AlunoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<AlunoResponse> listar() {
        return alunoRepository.findAll().stream().map(this::toResponse).toList();
    }

    public AlunoResponse criar(AlunoRequest request) {
        Aluno aluno = new Aluno();
        aluno.setNome(request.nome());
        aluno.setDataNascimento(request.dataNascimento());
        return toResponse(alunoRepository.save(aluno));
    }

    private AlunoResponse toResponse(Aluno aluno) {
        return new AlunoResponse(aluno.getId(), aluno.getNome(), aluno.getDataNascimento(), aluno.isAtivo());
    }
}


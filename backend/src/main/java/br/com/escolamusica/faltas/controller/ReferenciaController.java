package br.com.escolamusica.faltas.controller;

import br.com.escolamusica.faltas.dto.ReferenciaResponse;
import br.com.escolamusica.faltas.repository.InstrumentoRepository;
import br.com.escolamusica.faltas.repository.ProfessorRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ReferenciaController {
    private final InstrumentoRepository instrumentoRepository;
    private final ProfessorRepository professorRepository;

    public ReferenciaController(InstrumentoRepository instrumentoRepository, ProfessorRepository professorRepository) {
        this.instrumentoRepository = instrumentoRepository;
        this.professorRepository = professorRepository;
    }

    @GetMapping("/instrumentos")
    public List<ReferenciaResponse> instrumentos() {
        return instrumentoRepository.findAll().stream()
            .map(item -> new ReferenciaResponse(item.getId(), item.getNome()))
            .toList();
    }

    @GetMapping("/professores")
    public List<ReferenciaResponse> professores() {
        return professorRepository.findAll().stream()
            .map(item -> new ReferenciaResponse(item.getId(), item.getNome()))
            .toList();
    }
}


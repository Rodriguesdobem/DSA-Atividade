package br.com.escolamusica.faltas.controller;

import br.com.escolamusica.faltas.dto.TurmaRequest;
import br.com.escolamusica.faltas.dto.TurmaResponse;
import br.com.escolamusica.faltas.service.TurmaService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/turmas")
public class TurmaController {
    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @GetMapping
    public List<TurmaResponse> listar() {
        return turmaService.listar();
    }

    @PostMapping
    public TurmaResponse criar(@RequestBody TurmaRequest request) {
        return turmaService.criar(request);
    }
}


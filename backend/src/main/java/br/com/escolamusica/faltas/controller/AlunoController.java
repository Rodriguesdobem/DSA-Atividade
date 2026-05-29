package br.com.escolamusica.faltas.controller;

import br.com.escolamusica.faltas.dto.AlunoRequest;
import br.com.escolamusica.faltas.dto.AlunoResponse;
import br.com.escolamusica.faltas.service.AlunoService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/alunos")
public class AlunoController {
    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public List<AlunoResponse> listar() {
        return alunoService.listar();
    }

    @PostMapping
    public AlunoResponse criar(@RequestBody AlunoRequest request) {
        return alunoService.criar(request);
    }
}


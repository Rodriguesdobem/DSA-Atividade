package br.com.escolamusica.faltas.controller;

import br.com.escolamusica.faltas.dto.*;
import br.com.escolamusica.faltas.service.FaltaService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/faltas")
public class FaltaController {
    private final FaltaService faltaService;

    public FaltaController(FaltaService faltaService) {
        this.faltaService = faltaService;
    }

    @PostMapping
    public FaltaResponse registrar(@RequestBody FaltaRequest request) {
        return faltaService.registrar(request);
    }

    @GetMapping("/aluno/{alunoId}")
    public List<FaltaResponse> listarPorAluno(@PathVariable Long alunoId) {
        return faltaService.listarPorAluno(alunoId);
    }
}


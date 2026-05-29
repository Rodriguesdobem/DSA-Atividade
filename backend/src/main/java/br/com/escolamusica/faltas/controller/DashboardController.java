package br.com.escolamusica.faltas.controller;

import br.com.escolamusica.faltas.dto.ResumoAlunoFaltas;
import br.com.escolamusica.faltas.service.FaltaService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {
    private final FaltaService faltaService;

    public DashboardController(FaltaService faltaService) {
        this.faltaService = faltaService;
    }

    @GetMapping("/turmas/{turmaId}/faltas")
    public List<ResumoAlunoFaltas> resumoPorTurma(@PathVariable Long turmaId) {
        return faltaService.resumoPorTurma(turmaId);
    }
}


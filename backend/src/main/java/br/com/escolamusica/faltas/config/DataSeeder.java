package br.com.escolamusica.faltas.config;

import br.com.escolamusica.faltas.entity.*;
import br.com.escolamusica.faltas.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(
        UsuarioRepository usuarioRepository,
        InstrumentoRepository instrumentoRepository,
        ProfessorRepository professorRepository,
        AlunoRepository alunoRepository,
        TurmaRepository turmaRepository,
        PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (usuarioRepository.count() == 0) {
                Usuario admin = novoUsuario("Administrador", "admin@musica.com", Role.ADMIN, passwordEncoder);
                Usuario professorUser = novoUsuario("Professor Demo", "professor@musica.com", Role.PROFESSOR, passwordEncoder);
                Usuario responsavel = novoUsuario("Responsavel Demo", "responsavel@musica.com", Role.RESPONSAVEL, passwordEncoder);
                usuarioRepository.save(admin);
                usuarioRepository.save(professorUser);
                usuarioRepository.save(responsavel);
            }

            if (instrumentoRepository.count() == 0) {
                for (String nome : new String[]{"Violao", "Piano", "Bateria", "Canto"}) {
                    Instrumento instrumento = new Instrumento();
                    instrumento.setNome(nome);
                    instrumentoRepository.save(instrumento);
                }
            }

            if (professorRepository.count() == 0) {
                Professor professor = new Professor();
                professor.setNome("Professor Demo");
                professor.setEmail("professor@musica.com");
                professorRepository.save(professor);
            }

            if (alunoRepository.count() == 0) {
                for (String nome : new String[]{"Ana Silva", "Bruno Costa", "Carla Santos"}) {
                    Aluno aluno = new Aluno();
                    aluno.setNome(nome);
                    alunoRepository.save(aluno);
                }
            }

            if (turmaRepository.count() == 0) {
                Turma turma = new Turma();
                turma.setNome("Violao Iniciante");
                turma.setInstrumento(instrumentoRepository.findAll().get(0));
                turma.setProfessor(professorRepository.findAll().get(0));
                turma.setTotalAulasPrevistas(40);
                turma.setAlunos(new java.util.HashSet<>(alunoRepository.findAll()));
                turmaRepository.save(turma);
            }
        };
    }

    private Usuario novoUsuario(String nome, String email, Role role, PasswordEncoder passwordEncoder) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode("123456"));
        usuario.setRole(role);
        return usuario;
    }
}

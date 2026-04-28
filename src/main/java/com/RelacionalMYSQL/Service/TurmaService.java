package com.RelacionalMYSQL.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.RelacionalMYSQL.Entity.Turma;
import com.RelacionalMYSQL.Repository.TurmaRepository;

@Service
public class TurmaService {

    final private TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public List<Turma> buscarTodosUsuarios() {
        return turmaRepository.findAll();
    }

    public Turma buscarUsuariosPorId(Long id) {
        Optional<Turma> turma = turmaRepository.findById(id);
        return turma.orElse(null);
    }

    public Turma salvarUsuario(Turma turma) {
        return turmaRepository.save(turma);
    }

    public Turma atualizarUsuario(Long id, Turma turma) {
        Optional<Turma> exeTurma = turmaRepository.findById(id);

        if (exeTurma.isPresent()) {
            turma.setId(id);
            return turmaRepository.save(turma);
        } else {
            return null;
        }
    }

    public Boolean apagarUsuario(Long id) {
        Optional<Turma> exeTurma = turmaRepository.findById(id);

        if (exeTurma.isPresent()) {
            turmaRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
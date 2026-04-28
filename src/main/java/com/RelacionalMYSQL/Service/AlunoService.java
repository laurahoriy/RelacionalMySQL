package com.RelacionalMYSQL.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.RelacionalMYSQL.Entity.Aluno;
import com.RelacionalMYSQL.Repository.AlunoRepository;

@Service
public class AlunoService {

    final private AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> buscarTodosUsuarios() {
        return alunoRepository.findAll();
    }

    public Aluno buscarUsuariosPorId(Long id) {
        Optional<Aluno> aluno = alunoRepository.findById(id);
        return aluno.orElse(null);
    }

    public Aluno salvarUsuario(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public Aluno atualizarUsuario(Long id, Aluno aluno) {
        Optional<Aluno> exeAluno = alunoRepository.findById(id);

        if (exeAluno.isPresent()) {
            aluno.setId(id);
            return alunoRepository.save(aluno);
        } else {
            return null;
        }
    }

    public Boolean apagarUsuario(Long id) {
        Optional<Aluno> exeAluno = alunoRepository.findById(id);

        if (exeAluno.isPresent()) {
            alunoRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
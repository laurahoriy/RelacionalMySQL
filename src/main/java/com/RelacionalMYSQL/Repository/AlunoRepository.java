package com.RelacionalMYSQL.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RelacionalMYSQL.Entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno,Long>{

}

package com.example.pw2_3_passe_escolar.Repository;

import com.example.pw2_3_passe_escolar.Model.SolicitacaoCarteirinha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitacaoCarteirinhaRepository extends JpaRepository<SolicitacaoCarteirinha, Long> {
}

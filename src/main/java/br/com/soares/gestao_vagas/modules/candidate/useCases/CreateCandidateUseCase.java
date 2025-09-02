package br.com.soares.gestao_vagas.modules.candidate.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.soares.gestao_vagas.modules.candidate.CandidateEntity;
import br.com.soares.gestao_vagas.modules.candidate.CandidateRepository;

@Service
public class CreateCandidateUseCase {

  @Autowired
  private CandidateRepository candidateRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public CandidateEntity execute(CandidateEntity candidate) {
    this.candidateRepository.findByUsernameOrEmail(candidate.getUsername(), candidate.getEmail())
      .ifPresent(existingCandidate -> {
        throw new RuntimeException("Candidato com esse username ou email já existe");
      });

    candidate.setPassword(this.passwordEncoder.encode(candidate.getPassword()));

    return this.candidateRepository.save(candidate);
  }

}

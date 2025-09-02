package br.com.soares.gestao_vagas.modules.company.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.soares.gestao_vagas.modules.company.entities.CompanyEntity;
import br.com.soares.gestao_vagas.modules.company.repositories.CompanyRepository;

@Service
public class CreateCompanyUseCase {

  @Autowired
  private CompanyRepository companyRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public CompanyEntity execute(CompanyEntity companyEntity) {

    this.companyRepository.findByUsernameOrEmail(companyEntity.getUsername(), companyEntity.getEmail())
      .ifPresent(existingCompany -> {
        throw new RuntimeException("Empresa com esse username ou email já existe");
      });

    companyEntity.setPassword(this.passwordEncoder.encode(companyEntity.getPassword()));

    return this.companyRepository.save(companyEntity);

  }
  
}

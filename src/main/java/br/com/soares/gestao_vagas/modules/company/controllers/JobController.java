package br.com.soares.gestao_vagas.modules.company.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.soares.gestao_vagas.modules.company.dto.CreateJobDTO;
import br.com.soares.gestao_vagas.modules.company.entities.JobEntity;
import br.com.soares.gestao_vagas.modules.company.useCases.CreateJobUseCase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/company/job")
public class JobController {

  @Autowired
  private CreateJobUseCase createJobUseCase;

  @PostMapping("/")
  @PreAuthorize("hasRole('COMPANY')")
  public ResponseEntity<Object> create(@Valid @RequestBody CreateJobDTO createJobDTO, HttpServletRequest request) {
    try {
      String companyId = (String) request.getAttribute("companyId");

      JobEntity jobEntity = JobEntity.builder()
          .description(createJobDTO.getDescription())
          .benefits(createJobDTO.getBenefits())
          .level(createJobDTO.getLevel())
          .companyId(UUID.fromString(companyId))
          .build();

      this.createJobUseCase.execute(jobEntity);
      return ResponseEntity.status(201).body(jobEntity);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }

}

package pathology.lab.pathology.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pathology.lab.pathology.dto.TestResultDTO;
import pathology.lab.pathology.service.TestResultService;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class TestResultController {

  private final TestResultService testResultService;

  @PostMapping
  public ResponseEntity<TestResultDTO> submitResult(@RequestBody TestResultDTO dto) {
    return ResponseEntity.ok(testResultService.submitResult(dto));
  }
}
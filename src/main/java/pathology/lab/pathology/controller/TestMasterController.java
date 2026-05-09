package pathology.lab.pathology.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pathology.lab.pathology.dto.TestMasterDTO;
import pathology.lab.pathology.service.TestMasterService;

@RestController
@RequestMapping("/api/tests")
@CrossOrigin(origins = "http://localhost:4200")
@Slf4j
@RequiredArgsConstructor
public class TestMasterController {

  private final TestMasterService testService;

  @PostMapping
  public ResponseEntity<TestMasterDTO> createTest(@RequestBody TestMasterDTO dto) {
    log.info("REST request to save TestMaster: {}", dto.getName());
    return ResponseEntity.ok(testService.saveTest(dto));
  }

  @GetMapping
  public ResponseEntity<Page<TestMasterDTO>> getTests(
      @RequestParam(defaultValue = "") String search,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size) {

    log.info("REST request to get tests paged: search={}, page={}, size={}", search, page, size);
    return ResponseEntity.ok(testService.getAllTests(search, page, size));
  }

}
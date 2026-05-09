package pathology.lab.pathology.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pathology.lab.pathology.dto.TestOrderDTO;
import pathology.lab.pathology.service.TestOrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class TestOrderController {

  private final TestOrderService testOrderService;

  @PostMapping
  public ResponseEntity<TestOrderDTO> createOrder(@RequestBody TestOrderDTO dto) {
    return ResponseEntity.ok(testOrderService.createOrder(dto));
  }

  @GetMapping("/today")
  public ResponseEntity<Page<TestOrderDTO>> getTodayOrders(
      @RequestParam(required = false) String patientName,
      @RequestParam(required = false) String testName,
      @RequestParam(required = false) String status,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size) {

    return ResponseEntity.ok(testOrderService.getTodayOrders(patientName, testName, status, page, size));
  }
}
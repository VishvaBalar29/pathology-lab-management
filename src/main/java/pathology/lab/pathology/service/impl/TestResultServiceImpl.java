package pathology.lab.pathology.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pathology.lab.pathology.dto.TestResultDTO;
import pathology.lab.pathology.entity.TestOrder;
import pathology.lab.pathology.entity.TestResult;
import pathology.lab.pathology.mapper.TestResultMapper;
import pathology.lab.pathology.repository.TestOrderRepository;
import pathology.lab.pathology.repository.TestResultRepository;
import pathology.lab.pathology.service.TestResultService;

@Service
@Slf4j
@RequiredArgsConstructor
public class TestResultServiceImpl implements TestResultService {

  private final TestResultRepository resultRepo;
  private final TestOrderRepository orderRepo;
  private final TestResultMapper mapper;

  @Override
  @Transactional
  public TestResultDTO submitResult(TestResultDTO dto) {
    log.info("Submitting result for Order ID: {}", dto.getOrderId());

    TestOrder order = orderRepo.findById(dto.getOrderId())
        .orElseThrow(() -> new RuntimeException("Order not found"));

    TestResult result = mapper.toEntity(dto);
    result.setTestOrder(order);
    TestResult savedResult = resultRepo.save(result);

    order.setStatus("COMPLETED");
    orderRepo.save(order);

    return mapper.toDto(savedResult);
  }
}

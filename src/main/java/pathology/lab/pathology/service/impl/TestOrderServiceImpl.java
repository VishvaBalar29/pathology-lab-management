package pathology.lab.pathology.service.impl;

import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import pathology.lab.pathology.dto.TestOrderDTO;
import pathology.lab.pathology.entity.TestOrder;
import pathology.lab.pathology.mapper.TestOrderMapper;
import pathology.lab.pathology.repository.TestOrderRepository;
import pathology.lab.pathology.service.TestOrderService;

@Service
@Slf4j
@RequiredArgsConstructor
public class TestOrderServiceImpl implements TestOrderService {

  private final TestOrderRepository repository;
  private final TestOrderMapper mapper;

  @Override
  public TestOrderDTO createOrder(TestOrderDTO dto) {
    log.info("Creating order for patient: {}", dto.getPatientName());
    TestOrder entity = mapper.toEntity(dto);

    entity.setOrderNumber("ORD-" + System.currentTimeMillis());
    entity.setOrderDate(LocalDate.now());
    entity.setStatus("PENDING");

    return mapper.toDto(repository.save(entity));
  }

  @Override
  public Page<TestOrderDTO> getTodayOrders(String patientName, String testName, String status, int page, int size) {
    var pageable = PageRequest.of(page, size, Sort.by("id").descending());

    String pName = (patientName == null || patientName.isBlank()) ? null : patientName;
    String tName = (testName == null || testName.isBlank()) ? null : testName;
    String stat = (status == null || status.isBlank()) ? null : status;

    Page<TestOrder> entityPage = repository.findTodayOrders(
        LocalDate.now(),
        pName,
        tName,
        stat,
        pageable
    );

    return entityPage.map(mapper::toDto);
  }
}

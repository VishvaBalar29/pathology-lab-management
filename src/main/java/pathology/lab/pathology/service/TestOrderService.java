package pathology.lab.pathology.service;

import org.springframework.data.domain.Page;
import pathology.lab.pathology.dto.TestOrderDTO;

public interface TestOrderService {

  TestOrderDTO createOrder(TestOrderDTO dto);

  Page<TestOrderDTO> getTodayOrders(String patientName, String testName, String status, int page, int size);
}

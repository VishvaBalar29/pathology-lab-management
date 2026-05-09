package pathology.lab.pathology.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class TestOrderDTO {
  private Long id;
  private String orderNumber;
  private String patientName;
  private String phone;
  private LocalDate orderDate;
  private String status;
  private Long testId;
  private String testName;
}
package pathology.lab.pathology.dto;

import lombok.Data;

@Data
public class TestResultDTO {
  private Long id;
  private String resultValue;
  private String technicianNotes;
  private Long orderId;
}

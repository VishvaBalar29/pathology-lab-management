package pathology.lab.pathology.dto;

import lombok.Data;

@Data
public class TestMasterDTO {
  private Long id;
  private String name;
  private String code;
  private String sampleType;
  private String normalRange;
  private Double price;
}

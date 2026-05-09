package pathology.lab.pathology.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import lombok.Data;

@Entity
@Data
public class TestOrder {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String orderNumber;

  @Column(name = "patient_name", length = 255)
  private String patientName;
  private String phone;
  private LocalDate orderDate;
  private String status;

  @ManyToOne
  @JoinColumn(name = "test_id")
  private TestMaster test;
}
  package pathology.lab.pathology.repository;

  import java.time.LocalDate;
  import org.springframework.data.domain.Page;
  import org.springframework.data.domain.Pageable;
  import org.springframework.data.jpa.repository.JpaRepository;
  import org.springframework.data.jpa.repository.Query;
  import org.springframework.data.repository.query.Param;
  import pathology.lab.pathology.entity.TestOrder;

  public interface TestOrderRepository extends JpaRepository<TestOrder, Long> {

    @Query("SELECT o FROM TestOrder o JOIN o.test t WHERE o.orderDate = :date " +
        "AND (:patientName IS NULL OR LOWER(CAST(o.patientName AS string)) LIKE LOWER(CAST(CONCAT('%', :patientName, '%') AS text))) " +
        "AND (:testName IS NULL OR LOWER(CAST(t.name AS string)) LIKE LOWER(CAST(CONCAT('%', :testName, '%') AS text))) " +
        "AND (:status IS NULL OR o.status = :status)")
    Page<TestOrder> findTodayOrders(
        @Param("date") LocalDate date,
        @Param("patientName") String patientName,
        @Param("testName") String testName,
        @Param("status") String status,
        Pageable pageable
    );
  }

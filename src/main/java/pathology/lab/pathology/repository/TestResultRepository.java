package pathology.lab.pathology.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pathology.lab.pathology.entity.TestResult;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {

}
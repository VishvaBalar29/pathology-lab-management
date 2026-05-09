package pathology.lab.pathology.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pathology.lab.pathology.entity.TestMaster;

public interface TestMasterRepository extends JpaRepository<TestMaster, Long> {

  Page<TestMaster> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

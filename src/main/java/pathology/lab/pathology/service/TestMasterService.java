package pathology.lab.pathology.service;

import org.springframework.data.domain.Page;
import pathology.lab.pathology.dto.TestMasterDTO;

public interface TestMasterService {

  TestMasterDTO saveTest(TestMasterDTO dto);

  Page<TestMasterDTO> getAllTests(String search, int page, int size);

}
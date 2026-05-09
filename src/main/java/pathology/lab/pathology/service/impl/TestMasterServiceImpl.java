package pathology.lab.pathology.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import pathology.lab.pathology.dto.TestMasterDTO;
import pathology.lab.pathology.entity.TestMaster;
import pathology.lab.pathology.mapper.TestMasterMapper;
import pathology.lab.pathology.repository.TestMasterRepository;
import pathology.lab.pathology.service.TestMasterService;

@Service
@Slf4j
@RequiredArgsConstructor
public class TestMasterServiceImpl implements TestMasterService {

  private final TestMasterRepository repository;
  private final TestMasterMapper mapper;

  @Override
  public TestMasterDTO saveTest(TestMasterDTO dto) {
    log.info("Saving new pathology test: {}", dto.getName());
    TestMaster entity = mapper.toEntity(dto);
    TestMaster savedEntity = repository.save(entity);
    return mapper.toDto(savedEntity);
  }

  @Override
  public Page<TestMasterDTO> getAllTests(String search, int page, int size) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
    Page<TestMaster> entityPage;

    if (search != null && !search.isEmpty()) {
      entityPage = repository.findByNameContainingIgnoreCase(search, pageable);
    } else {
      entityPage = repository.findAll(pageable);
    }

    return entityPage.map(mapper::toDto);
  }
}
package pathology.lab.pathology.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pathology.lab.pathology.dto.TestResultDTO;
import pathology.lab.pathology.entity.TestResult;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TestResultMapper {

  @Mapping(source = "testOrder.id", target = "orderId")
  TestResultDTO toDto(TestResult entity);

  @Mapping(source = "orderId", target = "testOrder.id")
  TestResult toEntity(TestResultDTO dto);

  List<TestResultDTO> toDtoList(List<TestResult> entities);
}
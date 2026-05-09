package pathology.lab.pathology.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pathology.lab.pathology.dto.TestOrderDTO;
import pathology.lab.pathology.entity.TestOrder;

@Mapper(componentModel = "spring")
public interface TestOrderMapper {
  @Mapping(source = "test.id", target = "testId")
  @Mapping(source = "test.name", target = "testName")
  TestOrderDTO toDto(TestOrder entity);

  @Mapping(source = "testId", target = "test.id")
  TestOrder toEntity(TestOrderDTO dto);

  List<TestOrderDTO> toDtoList(List<TestOrder> entities);
}

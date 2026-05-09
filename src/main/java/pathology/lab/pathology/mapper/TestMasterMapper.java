package pathology.lab.pathology.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import pathology.lab.pathology.dto.TestMasterDTO;
import pathology.lab.pathology.entity.TestMaster;

@Mapper(componentModel = "spring")
public interface TestMasterMapper {

  TestMasterDTO toDto(TestMaster entity);

  TestMaster toEntity(TestMasterDTO dto);

  List<TestMasterDTO> toDtoList(List<TestMaster> entities);
}

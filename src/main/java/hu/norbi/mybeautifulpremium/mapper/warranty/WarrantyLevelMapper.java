package hu.norbi.mybeautifulpremium.mapper.warranty;

import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyLevelDto;
import hu.norbi.mybeautifulpremium.model.warranty.WarrantyLevel;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WarrantyLevelMapper {

    WarrantyLevel dtoToWarrantyLevel(WarrantyDto dto);
    WarrantyLevelDto warrantyLevelToDto(WarrantyLevel warrantyLevel);

    List<WarrantyLevel> dtoListToWarrantyLevelList(List<WarrantyLevelDto> dtoList);
    List<WarrantyLevelDto> warrantyLevelListToDtoList(List<WarrantyLevel> warrantyLevelList);
}

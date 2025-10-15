package hu.norbi.mybeautifulpremium.mapper.warranty;

import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyTypeDto;
import hu.norbi.mybeautifulpremium.model.warranty.WarrantyType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WarrantyTypeMapper {

    WarrantyType dtoToWarrantyType(WarrantyDto dto);
    WarrantyTypeDto warrantyTypeToDto(WarrantyType warrantyType);

    List<WarrantyType> dtosListToWarrantyTypeList(List<WarrantyTypeDto> warrantyTypeDtoList);
    List<WarrantyTypeDto> warrantyTypeListToDtoList(List<WarrantyType> warrantyTypeList);
}

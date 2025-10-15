package hu.norbi.mybeautifulpremium.mapper.warranty;

import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WarrantyMapper {

 Warranty toWarranty(WarrantyDto warrantyDto);
 WarrantyDto toWarrantyDto(Warranty warranty);

 List<Warranty> warrantyDtoLisToWarrantyList(List<WarrantyDto> warrantyDtoList);
 List<WarrantyDto> warrantyListToWarrantyDtoList(List<Warranty> warrantyDtoList);


    List<Warranty> warrantyListToWarrantyDtoList(Iterable<Warranty> warranties);
}

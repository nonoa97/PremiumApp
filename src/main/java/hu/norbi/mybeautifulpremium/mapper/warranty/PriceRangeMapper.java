package hu.norbi.mybeautifulpremium.mapper.warranty;

import hu.norbi.mybeautifulpremium.dto.warranty.PriceRangeDto;
import hu.norbi.mybeautifulpremium.model.warranty.PriceRange;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PriceRangeMapper {

    PriceRange dtoToPriceRange(PriceRangeDto dto);
    PriceRangeDto toPriceRangeDto(PriceRange priceRange);


    List<PriceRange> dtoListToPriceRangeList(List<PriceRangeDto> dtoList);
    List<PriceRangeDto> priceRangeListToDtoList(List<PriceRange> priceRangeList);
}

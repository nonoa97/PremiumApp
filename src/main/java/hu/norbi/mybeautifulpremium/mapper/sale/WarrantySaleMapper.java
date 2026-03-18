package hu.norbi.mybeautifulpremium.mapper.sale;


import hu.norbi.mybeautifulpremium.dto.sale.WarrantySaleDto;
import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WarrantySaleMapper {

    WarrantySale dtoToWarrantySale(WarrantySaleDto dto);
    WarrantySaleDto warrantySaleToDto(WarrantySale warrantySale);

    List<WarrantySale> dtosToWarrantySalesList(List<WarrantySaleDto> dtoList);
    List<WarrantySaleDto> warrantySalesToDtosList(List<WarrantySale> dtoList);
}

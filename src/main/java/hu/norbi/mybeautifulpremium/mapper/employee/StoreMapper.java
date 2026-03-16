package hu.norbi.mybeautifulpremium.mapper.employee;

import hu.norbi.mybeautifulpremium.dto.employee.StoreDto;
import hu.norbi.mybeautifulpremium.model.employee.Store;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface StoreMapper {

    Store toStore(StoreDto storeDto);
    StoreDto toStoreDto(Store store);

    List<StoreDto> toStoreDtoList(List<Store> stores);
    List<Store> toStoreList(List<StoreDto> stores);
}


package hu.norbi.mybeautifulpremium.mapper.employee;

import hu.norbi.mybeautifulpremium.dto.employee.PositionDto;
import hu.norbi.mybeautifulpremium.model.employee.Position;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PositionMapper {

    Position toPosition(PositionDto positionDto);
    PositionDto toPositionDto(Position position);

    List<PositionDto> toPositionDto(List<Position> positions);
    List<Position> toPositions(List<Position> positions);


}

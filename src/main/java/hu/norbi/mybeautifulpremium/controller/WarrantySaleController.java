package hu.norbi.mybeautifulpremium.controller;

import com.querydsl.core.types.Predicate;
import hu.norbi.mybeautifulpremium.dto.sale.WarrantySaleDto;
import hu.norbi.mybeautifulpremium.dto.sale.WarrantySaleSearchRequest;
import hu.norbi.mybeautifulpremium.mapper.sale.WarrantySaleMapper;
import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import hu.norbi.mybeautifulpremium.service.WarrantySaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sale/warranty")
public class WarrantySaleController {
    private final WarrantySaleService  warrantySaleService;
    private final WarrantySaleMapper  warrantySaleMapper;

    @PostMapping("/search")
    public List<WarrantySaleDto> searchWarrantySales(@Valid @RequestBody WarrantySaleSearchRequest request) {
        return warrantySaleMapper.warrantySalesToDtosList(
                warrantySaleService.searchWarrantySales(request)
        );
    }

    @PostMapping
    public WarrantySaleDto createWarrantySale(@Valid @RequestBody WarrantySaleDto warrantySaleDto) {
        return warrantySaleMapper.warrantySaleToDto(
                warrantySaleService.createWarrantySale(warrantySaleMapper.dtoToWarrantySale(warrantySaleDto)));
    }

}

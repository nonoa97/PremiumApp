package hu.norbi.mybeautifulpremium.controller;

import com.querydsl.core.types.Predicate;
import hu.norbi.mybeautifulpremium.dto.warranty.CreateWarrantyDto;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;
import hu.norbi.mybeautifulpremium.mapper.warranty.WarrantyMapper;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import hu.norbi.mybeautifulpremium.service.WarrantyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/warranty")
public class WarrantyController {

    private final WarrantyService warrantyService;
    private final WarrantyMapper warrantyMapper;


    @GetMapping("/search")
    public List<Warranty> searchWarranty(@QuerydslPredicate(root = Warranty.class) Predicate predicate) {
        return warrantyMapper.warrantyListToWarrantyDtoList(warrantyService.searchWarranty(predicate));

    }

    @PostMapping
    public WarrantyDto createWarranty(@RequestBody @Valid CreateWarrantyDto warrantyDto) {

        return warrantyMapper.toWarrantyDto(warrantyService.createWarranty(warrantyDto));
    }

    @DeleteMapping("/{id}")
    public void deleteWarranty(@PathVariable Long id) {
       warrantyService.deleteById(id);

    }

}

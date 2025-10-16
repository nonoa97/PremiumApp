package hu.norbi.mybeautifulpremium.controller;

import com.querydsl.core.types.Predicate;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyRequestDto;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;
import hu.norbi.mybeautifulpremium.mapper.warranty.WarrantyMapper;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import hu.norbi.mybeautifulpremium.service.WarrantyService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/warranty")
public class WarrantyController {

    private final WarrantyService warrantyService;
    private final WarrantyMapper warrantyMapper;


    @GetMapping("/search")
    public List<Warranty> searchWarranty(@QuerydslPredicate(root = Warranty.class) Predicate predicate,
                                         @RequestParam(required = false) Integer productPrice) {
        return warrantyMapper.warrantyListToWarrantyDtoList(warrantyService.searchWarranty(predicate, productPrice));

    }

    @PostMapping
    public WarrantyDto createWarranty(@RequestBody @Valid WarrantyRequestDto warrantyDto) {

        return warrantyMapper.toWarrantyDto(warrantyService.createWarranty(warrantyDto));
    }

    @DeleteMapping("/{id}")
    public void deleteWarranty(@PathVariable Long id) {
       warrantyService.deleteById(id);

    }

    @PutMapping("/{id}")
    public WarrantyDto updateWarranty(@PathVariable long id,
                                   @RequestParam(required = false) @Positive Integer price,
                                   @RequestParam(required = false) @Min(value = 1)  Integer multiplier ) {

        return warrantyMapper.toWarrantyDto(warrantyService.updateWarranty(id, price, multiplier));
    }

}

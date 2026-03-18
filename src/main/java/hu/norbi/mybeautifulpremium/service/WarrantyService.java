package hu.norbi.mybeautifulpremium.service;

import com.google.common.collect.Lists;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyRequestDto;
import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import hu.norbi.mybeautifulpremium.model.warranty.*;
import hu.norbi.mybeautifulpremium.repository.warranty.PriceRangeRepository;
import hu.norbi.mybeautifulpremium.repository.warranty.WarrantyLevelRepository;
import hu.norbi.mybeautifulpremium.repository.warranty.WarrantyRepository;
import hu.norbi.mybeautifulpremium.repository.warranty.WarrantyTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WarrantyService {

    private final WarrantyRepository warrantyRepository;
    private final WarrantyLevelRepository warrantyLevelRepository;
    private final WarrantyTypeRepository warrantyTypeRepository;
    private final PriceRangeRepository priceRangeRepository;

    public Iterable<Warranty> searchWarranty(Predicate predicate, Integer productPrice) {

        QWarranty w = QWarranty.warranty;

        Predicate finalPredicate = predicate;

        if (productPrice != null) {
            BooleanExpression priceCondition =
                    w.priceRange.minPrice.loe(productPrice)
                            .and(w.priceRange.maxPrice.goe(productPrice));
            finalPredicate = finalPredicate != null
                    ? ExpressionUtils.and(finalPredicate, priceCondition)
                    : priceCondition;
        }

        List<Warranty> warranties = (List<Warranty>) warrantyRepository.findAll(finalPredicate);
        return warrantyRepository.findAllWithRelations(warranties);
    }


    @Transactional
    public Warranty createWarranty(@Valid WarrantyRequestDto warrantyDto) {

        Warranty warranty = new Warranty();
        warranty.setPrice(warrantyDto.price());
        warranty.setCorporate(warrantyDto.isCorporate());
        warranty.setMultiplier(warrantyDto.multiplier());
        warranty.setDurationInYears(warrantyDto.durationInYears());

        WarrantyType type = warrantyTypeRepository.findById(warrantyDto.warrantyTypeId())
                .orElseThrow(() -> new EntityNotFoundException("WarrantyType not found with id: " + warrantyDto.warrantyTypeId()));

        WarrantyLevel level = warrantyLevelRepository.findById(warrantyDto.warrantyLevelId())
                .orElseThrow(() -> new EntityNotFoundException("WarrantyLevel not found with id: " + warrantyDto.warrantyLevelId()));

        PriceRange range = priceRangeRepository.findById(warrantyDto.priceRangeId())
                .orElseThrow(() -> new EntityNotFoundException("PriceRange not found with id: " + warrantyDto.priceRangeId()));


        warranty.setWarrantyType(type);
        warranty.setWarrantyLevel(level);
        warranty.setPriceRange(range);

        return warrantyRepository.save(warranty);

    }

    public void deleteById(Long id) {
        if (!warrantyRepository.existsById(id)) {
            throw new EntityNotFoundException("Warranty not found with id: " + id);
        }
        warrantyRepository.deleteById(id);

    }

    @Transactional
    public Warranty updateWarranty(long id, @Positive Integer price, @Min(value = 1) Integer multiplier) {
        Warranty warranty = warrantyRepository.findByIdWithRelations(id).orElseThrow(
                () -> new EntityNotFoundException("Warranty not found with id: " + id)
        );
        if(price !=null)
            warranty.setPrice(price);
        
        if(multiplier !=null)
            warranty.setMultiplier(multiplier);
        return warranty;
    }

    public Warranty findById(long id) {
        return  warrantyRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Warranty not found with id: " + id)
        );
    }
}

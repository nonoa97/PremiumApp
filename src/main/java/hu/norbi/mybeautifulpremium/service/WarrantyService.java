package hu.norbi.mybeautifulpremium.service;

import com.google.common.collect.Lists;
import com.querydsl.core.types.Predicate;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import hu.norbi.mybeautifulpremium.repository.warranty.WarrantyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarrantyService {

    private final WarrantyRepository warrantyRepository;

    public Iterable<Warranty> searchWarranty(Predicate predicate) {

        List<Warranty> warranties = Lists.newArrayList(warrantyRepository.findAll(predicate));
        warrantyRepository.findAllWithRelations(warranties);
        return warranties;
    }


}

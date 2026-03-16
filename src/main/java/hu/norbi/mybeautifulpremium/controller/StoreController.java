package hu.norbi.mybeautifulpremium.controller;

import hu.norbi.mybeautifulpremium.dto.employee.StoreDto;
import hu.norbi.mybeautifulpremium.mapper.employee.StoreMapper;
import hu.norbi.mybeautifulpremium.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/store")
public class StoreController {

    private final StoreService storeService;
    private final StoreMapper storeMapper;

    @GetMapping
    public List<StoreDto> getAllStores() {
        return storeMapper.toStoreDtoList(storeService.findAll());
    }

    @GetMapping("/{id}")
    public StoreDto getById(@PathVariable long id) {
        return storeMapper.toStoreDto(storeService.findById(id));
    }

    @GetMapping("/{storeCode}")
    public StoreDto getStoreByStoreCode(@PathVariable String storeCode) {
        return storeMapper.toStoreDto(storeService.findByStoreCode(storeCode));
    }

    @PostMapping
    public StoreDto createStore(@RequestBody StoreDto storeDto) {
        return storeMapper.toStoreDto(
                storeService.save(storeMapper.toStore(storeDto)));
    }

    @PutMapping
    public StoreDto updateStore(@RequestBody StoreDto storeDto) {
        return storeMapper.toStoreDto(
                storeService.save(storeMapper.toStore(storeDto)));
    }

}

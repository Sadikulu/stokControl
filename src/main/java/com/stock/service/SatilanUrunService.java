package com.stock.service;

import com.stock.controller.satilanUrunController.request.SatilanUrunRequest;
import com.stock.model.Products;
import com.stock.model.SatilanUrun;
import com.stock.model.dto.SatilanUrunDTO;
import com.stock.repository.SatilanUrunRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SatilanUrunService {

    private final SatilanUrunRepository satilanUrunRepository;
    private final ProductsService productsService;

    public SatilanUrunDTO saveSatilan(@Valid SatilanUrunRequest satilanUrunRequest) {
        SatilanUrun satilanUrun=new SatilanUrun();
        Products products=productsService.findProductsByName(satilanUrunRequest.getUrunAdi());
        satilanUrun.setAdet(satilanUrunRequest.getAdet());
        satilanUrun.setUrunAdi(satilanUrunRequest.getUrunAdi());
        satilanUrun.setToplamFiyat(products.getBirimSatisFiyati()*satilanUrunRequest.getAdet());
        satilanUrunRepository.save(satilanUrun);
        return getSatilanDTO(satilanUrun);
    }

//    public Page<SatilanUrunDTO> findAllWithPage(String query, Pageable pageable) {
//    }
//
//    public SatilanUrunDTO findsatilanById(Long id) {
//    }
//
//    public SatilanUrunDTO updateSatilan(Long id, @Valid SatilanUrunUpdateRequest satilanUrunUpdateRequest) {
//    }
//
//    public SatilanUrunDTO removeById(Long id) {
//    }

    private static @NotNull SatilanUrunDTO getSatilanDTO(SatilanUrun satilanUrun) {
        SatilanUrunDTO satilanUrunDTO=new SatilanUrunDTO();
        satilanUrunDTO.setId(satilanUrun.getId());
        satilanUrunDTO.setAdet(satilanUrun.getAdet());
        satilanUrunDTO.setUrunAdi(satilanUrun.getUrunAdi());
        satilanUrunDTO.setToplamFiyat(satilanUrun.getToplamFiyat());
        satilanUrunDTO.setCreateDate(satilanUrun.getCreateDate());
        satilanUrunDTO.setUpdateDate(satilanUrun.getUpdateDate());
        return satilanUrunDTO;
    }
}

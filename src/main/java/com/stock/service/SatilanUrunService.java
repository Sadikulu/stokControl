package com.stock.service;

import com.stock.constants.Constants;
import com.stock.controller.satilanUrunController.request.SatilanUrunRequest;
import com.stock.controller.satilanUrunController.request.SatilanUrunUpdateRequest;
import com.stock.exception.BadRequestException;
import com.stock.exception.ResourceNotFoundException;
import com.stock.model.Products;
import com.stock.model.SatilanUrun;
import com.stock.model.dto.SatilanUrunDTO;
import com.stock.repository.ProductsRepository;
import com.stock.repository.SatilanUrunRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SatilanUrunService {

    private final SatilanUrunRepository satilanUrunRepository;
    private final ProductsService productsService;
    private final ProductsRepository productsRepository;

    public SatilanUrun findSatilanUrunById(Long id) {
        return satilanUrunRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException(String.format(Constants.PRODUCTS_NOT_FOUND, id)));
    }

    public SatilanUrunDTO saveSatilan(@Valid SatilanUrunRequest satilanUrunRequest) {
        SatilanUrun satilanUrun = new SatilanUrun();
        Products products = productsService.findProductsByName(satilanUrunRequest.getUrunAdi());
        products.setMiktar(products.getMiktar() - satilanUrunRequest.getAdet());
        satilanUrun.setAdet(satilanUrunRequest.getAdet());
        satilanUrun.setUrunAdi(satilanUrunRequest.getUrunAdi());
        satilanUrun.setToplamFiyat(products.getBirimSatisFiyati() * satilanUrunRequest.getAdet());
        productsRepository.save(products);
        satilanUrunRepository.save(satilanUrun);
        return getSatilanDTO(satilanUrun);
    }

    public Page<SatilanUrunDTO> findAllWithPage(Pageable pageable) {
        Page<SatilanUrun> satilanUrun=satilanUrunRepository.findAll(pageable);
        return getPageDTO(satilanUrun);
    }

    public SatilanUrunDTO findSatilanById(Long id) {
        SatilanUrun satilanUrun=findSatilanUrunById(id);
        return getSatilanDTO(satilanUrun);
    }

    public SatilanUrunDTO updateSatilan(Long id, SatilanUrunUpdateRequest satilanUrunUpdateRequest) {
        SatilanUrun satilanUrun=findSatilanUrunById(id);

        if (satilanUrun.getBuiltin()) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }

        satilanUrun.setUrunAdi(satilanUrunUpdateRequest.getUrunAdi());
        satilanUrun.setUpdateDate(LocalDateTime.now());
        satilanUrun.setToplamFiyat(satilanUrunUpdateRequest.getToplamFiyat());
        satilanUrun.setAdet(satilanUrunUpdateRequest.getAdet());

        satilanUrunRepository.save(satilanUrun);
        return getSatilanDTO(satilanUrun);
    }

    public SatilanUrunDTO removeById(Long id) {
        SatilanUrun satilanUrun=findSatilanUrunById(id);
        if (satilanUrun.getBuiltin()) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }

        SatilanUrunDTO satilanUrunDTO = getSatilanDTO(satilanUrun);
        satilanUrunRepository.deleteById(id);
        return satilanUrunDTO;
    }

    private @NotNull SatilanUrunDTO getSatilanDTO(SatilanUrun satilanUrun) {
        SatilanUrunDTO satilanUrunDTO = new SatilanUrunDTO();
        satilanUrunDTO.setId(satilanUrun.getId());
        satilanUrunDTO.setAdet(satilanUrun.getAdet());
        satilanUrunDTO.setUrunAdi(satilanUrun.getUrunAdi());
        satilanUrunDTO.setToplamFiyat(satilanUrun.getToplamFiyat());
        satilanUrunDTO.setCreateDate(satilanUrun.getCreateDate());
        satilanUrunDTO.setUpdateDate(satilanUrun.getUpdateDate());
        return satilanUrunDTO;
    }

    private Page<SatilanUrunDTO> getPageDTO(Page<SatilanUrun> satilanUrunPage) {
        return satilanUrunPage.map(this::getSatilanDTO);
    }

}

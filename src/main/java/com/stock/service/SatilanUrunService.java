package com.stock.service;

import com.stock.controller.satilanUrunController.request.SatilanUrunRequest;
import com.stock.controller.satilanUrunController.request.SatilanUrunUpdateRequest;
import com.stock.model.dto.SatilanUrunDTO;
import com.stock.repository.SatilanUrunRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SatilanUrunService {

    private final SatilanUrunRepository satilanUrunRepository;

    public SatilanUrunDTO saveSatilan(@Valid SatilanUrunRequest satilanUrunRequest) {

    }

    public Page<SatilanUrunDTO> findAllWithPage(String query, Pageable pageable) {
    }

    public SatilanUrunDTO findsatilanById(Long id) {
    }

    public SatilanUrunDTO updateSatilan(Long id, @Valid SatilanUrunUpdateRequest satilanUrunUpdateRequest) {
    }

    public SatilanUrunDTO removeById(Long id) {
    }
}

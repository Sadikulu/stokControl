package com.stock.controller.satilanUrunController;

import com.stock.constants.Constants;
import com.stock.controller.categoryController.request.CategoryUpdateRequest;
import com.stock.controller.satilanUrunController.request.SatilanUrunRequest;
import com.stock.controller.satilanUrunController.request.SatilanUrunUpdateRequest;
import com.stock.model.dto.CategoryDTO;
import com.stock.model.dto.SatilanUrunDTO;
import com.stock.response.MessageResponse;
import com.stock.service.SatilanUrunService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/satilan")
@RequiredArgsConstructor
public class SatilanUrunController {

    private final SatilanUrunService satilanUrunService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<MessageResponse> saveSatilan(@Valid @RequestBody SatilanUrunRequest satilanUrunRequest) {
        SatilanUrunDTO satilanUrunDTO = satilanUrunService.saveSatilan(satilanUrunRequest);
        MessageResponse response = new MessageResponse(Constants.CATEGORY_SUCCESSFULLY_SAVED, true, satilanUrunDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

//    @GetMapping()
//    public ResponseEntity<Page<SatilanUrunDTO>> getAllSatilanUrunWithPage(@RequestParam(value = "q", required = false) String query,
//                                                                          @RequestParam("page") int page,
//                                                                          @RequestParam("size") int size, @RequestParam("sort") String prop,
//                                                                          @RequestParam(value = "direction", required = false, defaultValue = "DESC") Sort.Direction direction) {
//        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, prop));
//        Page<SatilanUrunDTO> pageDTO = satilanUrunService.findAllWithPage(query, pageable);
//        return ResponseEntity.ok(pageDTO);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<SatilanUrunDTO> getSatilanById(@PathVariable Long id) {
//        SatilanUrunDTO satilanUrunDTO = satilanUrunService.findsatilanById(id);
//        return ResponseEntity.ok(satilanUrunDTO);
//    }
//
//    @PutMapping("/update/{id}")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
//    public ResponseEntity<MessageResponse> updateSatilan(@PathVariable Long id,
//                                                         @Valid @RequestBody SatilanUrunUpdateRequest satilanUrunUpdateRequest) {
//        SatilanUrunDTO satilanUrunDTO = satilanUrunService.updateSatilan(id, satilanUrunUpdateRequest);
//        MessageResponse response = new MessageResponse(Constants.CATEGORY_SUCCESSFULLY_UPDATED, true, satilanUrunDTO);
//        return ResponseEntity.ok(response);
//    }
//
//
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
//    public ResponseEntity<MessageResponse> deleteSatilan(@PathVariable Long id) {
//        SatilanUrunDTO satilanUrunDTO = satilanUrunService.removeById(id);
//        MessageResponse response = new MessageResponse(Constants.CATEGORY_SUCCESSFULLY_DELETED, true, satilanUrunDTO);
//        return ResponseEntity.ok(response);
//    }

}
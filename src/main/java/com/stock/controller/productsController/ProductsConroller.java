package com.stock.controller.productsController;

import com.stock.constants.Constants;
import com.stock.controller.productsController.request.ProductsRequest;
import com.stock.controller.productsController.request.ProductsUpdateRequest;
import com.stock.model.dto.ProductsDTO;
import com.stock.response.MessageResponse;
import com.stock.service.ProductsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductsConroller {

    private final ProductsService productsService;

    @PostMapping("/admin")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<MessageResponse> saveProduct(@Valid @RequestBody ProductsRequest productsRequest) {
        ProductsDTO productDTO = productsService.saveProduct(productsRequest);
        MessageResponse response = new MessageResponse(Constants.PRODUCT_SUCCESSFULLY_SAVED, true, productDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<PageImpl<ProductsDTO>> getProducts(@RequestParam(value = "q", required = false) String query,
                                                             @RequestParam(value = "categories", required = false) List<Long> categoryId,
                                                             @RequestParam("page") int page,
                                                             @RequestParam("size") int size,
                                                             @RequestParam("sort") String prop,
                                                             @RequestParam(value = "direction",
                                                                     required = false,
                                                                     defaultValue = "DESC") Sort.Direction direction) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, prop));
        PageImpl<ProductsDTO> productDTO = productsService.findAllWithQueryAndPage(query, categoryId, pageable);
        return ResponseEntity.ok(productDTO);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductsDTO> getProductWithId(@PathVariable Long id) {
        ProductsDTO productDTO = productsService.getProductDTOById(id);
        return ResponseEntity.ok(productDTO);
    }

    @PutMapping("/{id}/admin")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<MessageResponse> updateProduct(@PathVariable Long id,
                                                         @Valid @RequestBody ProductsUpdateRequest productsUpdateRequest) {
        ProductsDTO productDTO = productsService.updateProduct(id, productsUpdateRequest);
        MessageResponse response = new MessageResponse(Constants.PRODUCT_SUCCESSFULLY_UPDATED, true, productDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/admin")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<MessageResponse> deleteProduct(@PathVariable Long id) {
        ProductsDTO productDTO = productsService.removeById(id);
        MessageResponse response = new MessageResponse(Constants.PRODUCT_SUCCESSFULLY_DELETED, true, productDTO);
        return ResponseEntity.ok(response);
    }
}

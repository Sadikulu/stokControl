package com.stock.controller.productsController.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductsRequest {
    @NotBlank
    private String urunAdi;

    @NotBlank
    private Integer miktar;

    @NotBlank
    private String birim;

    @NotBlank
    private Long birimAlisFiyati;

    @NotBlank
    private Long birimSatisFiyati;

    @NotBlank
    private Long stokAdedi;

    @NotBlank
    private Boolean builtin;


}

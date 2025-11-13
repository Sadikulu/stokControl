package com.stock.controller.productsController.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductsUpdateRequest {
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

    @NotNull
    private LocalDateTime updateDate;

}

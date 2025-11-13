package com.stock.model.dto;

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
public class ProductsDTO {

    private String urunAdi;

    private Integer miktar;

    private String birim;

    private Long birimAlisFiyati;

    private Long birimSatisFiyati;

    private Long stokAdedi;

    private Boolean builtin;

    private LocalDateTime createDate;

    private LocalDateTime updateDate;

}

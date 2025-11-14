package com.stock.model.dto;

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

    private Boolean builtin;

    private LocalDateTime createDate;

    private LocalDateTime updateDate;

}

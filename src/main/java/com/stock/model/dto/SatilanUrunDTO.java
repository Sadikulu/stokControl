package com.stock.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SatilanUrunDTO {

    private Long id;

    private Integer adet;

    private Long toplamFiyat;

    private String urunAdi;

    private LocalDate createDate;

    private LocalDateTime updateDate;

}

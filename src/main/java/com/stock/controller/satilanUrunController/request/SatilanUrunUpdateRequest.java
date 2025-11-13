package com.stock.controller.satilanUrunController.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SatilanUrunUpdateRequest {

    private Integer adet;

    private Long toplamFiyat;

    private String urunAdi;

}

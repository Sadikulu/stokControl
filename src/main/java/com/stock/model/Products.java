package com.stock.model;

import jakarta.persistence.*;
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
@Entity
@Table(name = "t_products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    @NotNull
    private LocalDateTime createDate;

    @NotNull
    private LocalDateTime updateDate;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "satilanUrun_id")
    private SatilanUrun satilanUrun;

}

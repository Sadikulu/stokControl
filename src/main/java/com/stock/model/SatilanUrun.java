package com.stock.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "t_satis")
public class SatilanUrun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer adet;

    @Column
    private Long toplamFiyat;

    @Column
    private String urunAdi;

    @Column
    private Boolean builtin=false;

    @JsonIgnore
    @OneToMany(mappedBy = "satilanUrun")
    private List<Products> product = new ArrayList<>();

    @NotNull
    private LocalDate createDate=LocalDate.now();

    @NotNull
    private LocalDateTime updateDate;

}

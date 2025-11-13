package com.stock.repository;

import com.stock.model.SatilanUrun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SatilanUrunRepository extends JpaRepository<SatilanUrun,Long> {

}

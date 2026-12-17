package com.devsuperior.dsmeta.repositories;

import com.devsuperior.dsmeta.projections.ReportProjection;
import com.devsuperior.dsmeta.projections.SummaryProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.dsmeta.entities.Sale;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    //CONSULTAS SQL

    @Query(nativeQuery = true, value =
            "SELECT tb_sales.id, tb_sales.date, tb_sales.amount, tb_seller.name AS sellerName "
                    + "FROM tb_sales "
                    + "INNER JOIN tb_seller ON tb_sales.seller_id = tb_seller.id "
                    + "WHERE tb_sales.date BETWEEN :min AND :max "
                    + "AND LOWER(tb_seller.name) LIKE LOWER(CONCAT('%', :name, '%')) ")
    Page<ReportProjection> search1(LocalDate min, LocalDate max, String name, Pageable pageable);


    @Query(nativeQuery = true, value = "SELECT tb_seller.name AS sellerName, SUM(tb_sales.amount) AS sum " +
            "FROM tb_seller " +
            "INNER JOIN tb_sales ON tb_sales.seller_id = tb_seller.id " +
            "WHERE tb_sales.date BETWEEN :min AND :max " +
            "GROUP BY tb_seller.name ")
    List<SummaryProjection> search2(LocalDate min, LocalDate max);
}

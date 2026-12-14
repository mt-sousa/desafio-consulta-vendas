package com.devsuperior.dsmeta.services;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;

import com.devsuperior.dsmeta.projections.ReportProjection;
import com.devsuperior.dsmeta.projections.SummaryProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.repositories.SaleRepository;

@Service
public class SaleService {

	@Autowired
	private SaleRepository repository;
	
	public SaleMinDTO findById(Long id) {
		Optional<Sale> result = repository.findById(id);
		Sale entity = result.get();
		return new SaleMinDTO(entity);
	}

	//BUSCA PAGINADA - RELATÓRIO DE VENDAS
	public Page<ReportProjection> salesReport(String minDate, String maxDate, String name, Pageable pageable){
		LocalDate today = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
		LocalDate max = maxDate.equals("") ? today : LocalDate.parse(maxDate);
		LocalDate min = minDate.equals("") ? max.minusYears(1L) : LocalDate.parse(minDate);
		return repository.search1(min, max, name, pageable);
	}

	//BUSCA PAGINADA - SUMÁRIO POR VENDEDOR
	public Page<SummaryProjection> salesSummary(String minDate, String maxDate, Pageable pageable){
		LocalDate today = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
		LocalDate max = maxDate.isBlank() ? today : LocalDate.parse(maxDate);
		LocalDate min = minDate.isBlank() ? max.minusYears(1L) : LocalDate.parse(minDate);
		return repository.search2(min, max, pageable);
	}
}



package com.devsuperior.dsmeta.dto;

// Total vendido por um vendedor no período
public class SaleSummaryDTO {

	private String sellerName;
	private Double total;

	// Construtor usado pela JPQL "SELECT new ...SaleSummaryDTO(...)"
	public SaleSummaryDTO(String sellerName, Double total) {
		this.sellerName = sellerName;
		this.total = total;
	}

	public String getSellerName() {
		return sellerName;
	}

	public Double getTotal() {
		return total;
	}
}

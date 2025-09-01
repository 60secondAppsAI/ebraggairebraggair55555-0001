package com.ebraggairebraggair55555.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PromotionalOfferPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<PromotionalOfferDTO> promotionalOffers;
}






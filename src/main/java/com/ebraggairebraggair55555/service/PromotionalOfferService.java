package com.ebraggairebraggair55555.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggairebraggair55555.domain.PromotionalOffer;
import com.ebraggairebraggair55555.dto.PromotionalOfferDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferSearchDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferPageDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferConvertCriteriaDTO;
import com.ebraggairebraggair55555.service.GenericService;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PromotionalOfferService extends GenericService<PromotionalOffer, Integer> {

	List<PromotionalOffer> findAll();

	ResultDTO addPromotionalOffer(PromotionalOfferDTO promotionalOfferDTO, RequestDTO requestDTO);

	ResultDTO updatePromotionalOffer(PromotionalOfferDTO promotionalOfferDTO, RequestDTO requestDTO);

    Page<PromotionalOffer> getAllPromotionalOffers(Pageable pageable);

    Page<PromotionalOffer> getAllPromotionalOffers(Specification<PromotionalOffer> spec, Pageable pageable);

	ResponseEntity<PromotionalOfferPageDTO> getPromotionalOffers(PromotionalOfferSearchDTO promotionalOfferSearchDTO);
	
	List<PromotionalOfferDTO> convertPromotionalOffersToPromotionalOfferDTOs(List<PromotionalOffer> promotionalOffers, PromotionalOfferConvertCriteriaDTO convertCriteria);

	PromotionalOfferDTO getPromotionalOfferDTOById(Integer promotionalOfferId);







}






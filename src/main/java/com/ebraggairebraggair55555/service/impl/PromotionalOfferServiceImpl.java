package com.ebraggairebraggair55555.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.service.GenericService;
import com.ebraggairebraggair55555.service.impl.GenericServiceImpl;
import com.ebraggairebraggair55555.dao.PromotionalOfferDAO;
import com.ebraggairebraggair55555.domain.PromotionalOffer;
import com.ebraggairebraggair55555.dto.PromotionalOfferDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferSearchDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferPageDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferConvertCriteriaDTO;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;
import com.ebraggairebraggair55555.service.PromotionalOfferService;
import com.ebraggairebraggair55555.util.ControllerUtils;





@Service
public class PromotionalOfferServiceImpl extends GenericServiceImpl<PromotionalOffer, Integer> implements PromotionalOfferService {

    private final static Logger logger = LoggerFactory.getLogger(PromotionalOfferServiceImpl.class);

	@Autowired
	PromotionalOfferDAO promotionalOfferDao;

	


	@Override
	public GenericDAO<PromotionalOffer, Integer> getDAO() {
		return (GenericDAO<PromotionalOffer, Integer>) promotionalOfferDao;
	}
	
	public List<PromotionalOffer> findAll () {
		List<PromotionalOffer> promotionalOffers = promotionalOfferDao.findAll();
		
		return promotionalOffers;	
		
	}

	public ResultDTO addPromotionalOffer(PromotionalOfferDTO promotionalOfferDTO, RequestDTO requestDTO) {

		PromotionalOffer promotionalOffer = new PromotionalOffer();

		promotionalOffer.setPromotionalOfferId(promotionalOfferDTO.getPromotionalOfferId());


		promotionalOffer.setDescription(promotionalOfferDTO.getDescription());


		promotionalOffer.setValidUntil(promotionalOfferDTO.getValidUntil());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		promotionalOffer = promotionalOfferDao.save(promotionalOffer);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PromotionalOffer> getAllPromotionalOffers(Pageable pageable) {
		return promotionalOfferDao.findAll(pageable);
	}

	public Page<PromotionalOffer> getAllPromotionalOffers(Specification<PromotionalOffer> spec, Pageable pageable) {
		return promotionalOfferDao.findAll(spec, pageable);
	}

	public ResponseEntity<PromotionalOfferPageDTO> getPromotionalOffers(PromotionalOfferSearchDTO promotionalOfferSearchDTO) {
	
			Integer promotionalOfferId = promotionalOfferSearchDTO.getPromotionalOfferId(); 
 			String description = promotionalOfferSearchDTO.getDescription(); 
   			String sortBy = promotionalOfferSearchDTO.getSortBy();
			String sortOrder = promotionalOfferSearchDTO.getSortOrder();
			String searchQuery = promotionalOfferSearchDTO.getSearchQuery();
			Integer page = promotionalOfferSearchDTO.getPage();
			Integer size = promotionalOfferSearchDTO.getSize();

	        Specification<PromotionalOffer> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, promotionalOfferId, "promotionalOfferId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<PromotionalOffer> promotionalOffers = this.getAllPromotionalOffers(spec, pageable);
		
		//System.out.println(String.valueOf(promotionalOffers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(promotionalOffers.getTotalPages()));
		
		List<PromotionalOffer> promotionalOffersList = promotionalOffers.getContent();
		
		PromotionalOfferConvertCriteriaDTO convertCriteria = new PromotionalOfferConvertCriteriaDTO();
		List<PromotionalOfferDTO> promotionalOfferDTOs = this.convertPromotionalOffersToPromotionalOfferDTOs(promotionalOffersList,convertCriteria);
		
		PromotionalOfferPageDTO promotionalOfferPageDTO = new PromotionalOfferPageDTO();
		promotionalOfferPageDTO.setPromotionalOffers(promotionalOfferDTOs);
		promotionalOfferPageDTO.setTotalElements(promotionalOffers.getTotalElements());
		return ResponseEntity.ok(promotionalOfferPageDTO);
	}

	public List<PromotionalOfferDTO> convertPromotionalOffersToPromotionalOfferDTOs(List<PromotionalOffer> promotionalOffers, PromotionalOfferConvertCriteriaDTO convertCriteria) {
		
		List<PromotionalOfferDTO> promotionalOfferDTOs = new ArrayList<PromotionalOfferDTO>();
		
		for (PromotionalOffer promotionalOffer : promotionalOffers) {
			promotionalOfferDTOs.add(convertPromotionalOfferToPromotionalOfferDTO(promotionalOffer,convertCriteria));
		}
		
		return promotionalOfferDTOs;

	}
	
	public PromotionalOfferDTO convertPromotionalOfferToPromotionalOfferDTO(PromotionalOffer promotionalOffer, PromotionalOfferConvertCriteriaDTO convertCriteria) {
		
		PromotionalOfferDTO promotionalOfferDTO = new PromotionalOfferDTO();
		
		promotionalOfferDTO.setPromotionalOfferId(promotionalOffer.getPromotionalOfferId());

	
		promotionalOfferDTO.setDescription(promotionalOffer.getDescription());

	
		promotionalOfferDTO.setValidUntil(promotionalOffer.getValidUntil());

	

		
		return promotionalOfferDTO;
	}

	public ResultDTO updatePromotionalOffer(PromotionalOfferDTO promotionalOfferDTO, RequestDTO requestDTO) {
		
		PromotionalOffer promotionalOffer = promotionalOfferDao.getById(promotionalOfferDTO.getPromotionalOfferId());

		promotionalOffer.setPromotionalOfferId(ControllerUtils.setValue(promotionalOffer.getPromotionalOfferId(), promotionalOfferDTO.getPromotionalOfferId()));

		promotionalOffer.setDescription(ControllerUtils.setValue(promotionalOffer.getDescription(), promotionalOfferDTO.getDescription()));

		promotionalOffer.setValidUntil(ControllerUtils.setValue(promotionalOffer.getValidUntil(), promotionalOfferDTO.getValidUntil()));



        promotionalOffer = promotionalOfferDao.save(promotionalOffer);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PromotionalOfferDTO getPromotionalOfferDTOById(Integer promotionalOfferId) {
	
		PromotionalOffer promotionalOffer = promotionalOfferDao.getById(promotionalOfferId);
			
		
		PromotionalOfferConvertCriteriaDTO convertCriteria = new PromotionalOfferConvertCriteriaDTO();
		return(this.convertPromotionalOfferToPromotionalOfferDTO(promotionalOffer,convertCriteria));
	}







}

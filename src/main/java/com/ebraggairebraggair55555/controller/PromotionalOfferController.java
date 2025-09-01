package com.ebraggairebraggair55555.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.ebraggairebraggair55555.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.ebraggairebraggair55555.domain.PromotionalOffer;
import com.ebraggairebraggair55555.dto.PromotionalOfferDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferSearchDTO;
import com.ebraggairebraggair55555.dto.PromotionalOfferPageDTO;
import com.ebraggairebraggair55555.service.PromotionalOfferService;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/promotionalOffer")
@RestController
public class PromotionalOfferController {

	private final static Logger logger = LoggerFactory.getLogger(PromotionalOfferController.class);

	@Autowired
	PromotionalOfferService promotionalOfferService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PromotionalOffer> getAll() {

		List<PromotionalOffer> promotionalOffers = promotionalOfferService.findAll();
		
		return promotionalOffers;	
	}

	@GetMapping(value = "/{promotionalOfferId}")
	@ResponseBody
	public PromotionalOfferDTO getPromotionalOffer(@PathVariable Integer promotionalOfferId) {
		
		return (promotionalOfferService.getPromotionalOfferDTOById(promotionalOfferId));
	}

 	@RequestMapping(value = "/addPromotionalOffer", method = RequestMethod.POST)
	public ResponseEntity<?> addPromotionalOffer(@RequestBody PromotionalOfferDTO promotionalOfferDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = promotionalOfferService.addPromotionalOffer(promotionalOfferDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/promotionalOffers")
	public ResponseEntity<PromotionalOfferPageDTO> getPromotionalOffers(PromotionalOfferSearchDTO promotionalOfferSearchDTO) {
 
		return promotionalOfferService.getPromotionalOffers(promotionalOfferSearchDTO);
	}	

	@RequestMapping(value = "/updatePromotionalOffer", method = RequestMethod.POST)
	public ResponseEntity<?> updatePromotionalOffer(@RequestBody PromotionalOfferDTO promotionalOfferDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = promotionalOfferService.updatePromotionalOffer(promotionalOfferDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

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

import com.ebraggairebraggair55555.domain.Neighborhood;
import com.ebraggairebraggair55555.dto.NeighborhoodDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodSearchDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodPageDTO;
import com.ebraggairebraggair55555.service.NeighborhoodService;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/neighborhood")
@RestController
public class NeighborhoodController {

	private final static Logger logger = LoggerFactory.getLogger(NeighborhoodController.class);

	@Autowired
	NeighborhoodService neighborhoodService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Neighborhood> getAll() {

		List<Neighborhood> neighborhoods = neighborhoodService.findAll();
		
		return neighborhoods;	
	}

	@GetMapping(value = "/{neighborhoodId}")
	@ResponseBody
	public NeighborhoodDTO getNeighborhood(@PathVariable Integer neighborhoodId) {
		
		return (neighborhoodService.getNeighborhoodDTOById(neighborhoodId));
	}

 	@RequestMapping(value = "/addNeighborhood", method = RequestMethod.POST)
	public ResponseEntity<?> addNeighborhood(@RequestBody NeighborhoodDTO neighborhoodDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = neighborhoodService.addNeighborhood(neighborhoodDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/neighborhoods")
	public ResponseEntity<NeighborhoodPageDTO> getNeighborhoods(NeighborhoodSearchDTO neighborhoodSearchDTO) {
 
		return neighborhoodService.getNeighborhoods(neighborhoodSearchDTO);
	}	

	@RequestMapping(value = "/updateNeighborhood", method = RequestMethod.POST)
	public ResponseEntity<?> updateNeighborhood(@RequestBody NeighborhoodDTO neighborhoodDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = neighborhoodService.updateNeighborhood(neighborhoodDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

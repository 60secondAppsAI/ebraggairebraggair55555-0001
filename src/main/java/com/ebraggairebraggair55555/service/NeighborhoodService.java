package com.ebraggairebraggair55555.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggairebraggair55555.domain.Neighborhood;
import com.ebraggairebraggair55555.dto.NeighborhoodDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodSearchDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodPageDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodConvertCriteriaDTO;
import com.ebraggairebraggair55555.service.GenericService;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface NeighborhoodService extends GenericService<Neighborhood, Integer> {

	List<Neighborhood> findAll();

	ResultDTO addNeighborhood(NeighborhoodDTO neighborhoodDTO, RequestDTO requestDTO);

	ResultDTO updateNeighborhood(NeighborhoodDTO neighborhoodDTO, RequestDTO requestDTO);

    Page<Neighborhood> getAllNeighborhoods(Pageable pageable);

    Page<Neighborhood> getAllNeighborhoods(Specification<Neighborhood> spec, Pageable pageable);

	ResponseEntity<NeighborhoodPageDTO> getNeighborhoods(NeighborhoodSearchDTO neighborhoodSearchDTO);
	
	List<NeighborhoodDTO> convertNeighborhoodsToNeighborhoodDTOs(List<Neighborhood> neighborhoods, NeighborhoodConvertCriteriaDTO convertCriteria);

	NeighborhoodDTO getNeighborhoodDTOById(Integer neighborhoodId);







}






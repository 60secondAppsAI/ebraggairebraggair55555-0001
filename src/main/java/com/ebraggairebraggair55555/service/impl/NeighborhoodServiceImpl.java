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
import com.ebraggairebraggair55555.dao.NeighborhoodDAO;
import com.ebraggairebraggair55555.domain.Neighborhood;
import com.ebraggairebraggair55555.dto.NeighborhoodDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodSearchDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodPageDTO;
import com.ebraggairebraggair55555.dto.NeighborhoodConvertCriteriaDTO;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;
import com.ebraggairebraggair55555.service.NeighborhoodService;
import com.ebraggairebraggair55555.util.ControllerUtils;





@Service
public class NeighborhoodServiceImpl extends GenericServiceImpl<Neighborhood, Integer> implements NeighborhoodService {

    private final static Logger logger = LoggerFactory.getLogger(NeighborhoodServiceImpl.class);

	@Autowired
	NeighborhoodDAO neighborhoodDao;

	


	@Override
	public GenericDAO<Neighborhood, Integer> getDAO() {
		return (GenericDAO<Neighborhood, Integer>) neighborhoodDao;
	}
	
	public List<Neighborhood> findAll () {
		List<Neighborhood> neighborhoods = neighborhoodDao.findAll();
		
		return neighborhoods;	
		
	}

	public ResultDTO addNeighborhood(NeighborhoodDTO neighborhoodDTO, RequestDTO requestDTO) {

		Neighborhood neighborhood = new Neighborhood();

		neighborhood.setNeighborhoodId(neighborhoodDTO.getNeighborhoodId());


		neighborhood.setName(neighborhoodDTO.getName());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		neighborhood = neighborhoodDao.save(neighborhood);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Neighborhood> getAllNeighborhoods(Pageable pageable) {
		return neighborhoodDao.findAll(pageable);
	}

	public Page<Neighborhood> getAllNeighborhoods(Specification<Neighborhood> spec, Pageable pageable) {
		return neighborhoodDao.findAll(spec, pageable);
	}

	public ResponseEntity<NeighborhoodPageDTO> getNeighborhoods(NeighborhoodSearchDTO neighborhoodSearchDTO) {
	
			Integer neighborhoodId = neighborhoodSearchDTO.getNeighborhoodId(); 
 			String name = neighborhoodSearchDTO.getName(); 
 			String sortBy = neighborhoodSearchDTO.getSortBy();
			String sortOrder = neighborhoodSearchDTO.getSortOrder();
			String searchQuery = neighborhoodSearchDTO.getSearchQuery();
			Integer page = neighborhoodSearchDTO.getPage();
			Integer size = neighborhoodSearchDTO.getSize();

	        Specification<Neighborhood> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, neighborhoodId, "neighborhoodId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Neighborhood> neighborhoods = this.getAllNeighborhoods(spec, pageable);
		
		//System.out.println(String.valueOf(neighborhoods.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(neighborhoods.getTotalPages()));
		
		List<Neighborhood> neighborhoodsList = neighborhoods.getContent();
		
		NeighborhoodConvertCriteriaDTO convertCriteria = new NeighborhoodConvertCriteriaDTO();
		List<NeighborhoodDTO> neighborhoodDTOs = this.convertNeighborhoodsToNeighborhoodDTOs(neighborhoodsList,convertCriteria);
		
		NeighborhoodPageDTO neighborhoodPageDTO = new NeighborhoodPageDTO();
		neighborhoodPageDTO.setNeighborhoods(neighborhoodDTOs);
		neighborhoodPageDTO.setTotalElements(neighborhoods.getTotalElements());
		return ResponseEntity.ok(neighborhoodPageDTO);
	}

	public List<NeighborhoodDTO> convertNeighborhoodsToNeighborhoodDTOs(List<Neighborhood> neighborhoods, NeighborhoodConvertCriteriaDTO convertCriteria) {
		
		List<NeighborhoodDTO> neighborhoodDTOs = new ArrayList<NeighborhoodDTO>();
		
		for (Neighborhood neighborhood : neighborhoods) {
			neighborhoodDTOs.add(convertNeighborhoodToNeighborhoodDTO(neighborhood,convertCriteria));
		}
		
		return neighborhoodDTOs;

	}
	
	public NeighborhoodDTO convertNeighborhoodToNeighborhoodDTO(Neighborhood neighborhood, NeighborhoodConvertCriteriaDTO convertCriteria) {
		
		NeighborhoodDTO neighborhoodDTO = new NeighborhoodDTO();
		
		neighborhoodDTO.setNeighborhoodId(neighborhood.getNeighborhoodId());

	
		neighborhoodDTO.setName(neighborhood.getName());

	

		
		return neighborhoodDTO;
	}

	public ResultDTO updateNeighborhood(NeighborhoodDTO neighborhoodDTO, RequestDTO requestDTO) {
		
		Neighborhood neighborhood = neighborhoodDao.getById(neighborhoodDTO.getNeighborhoodId());

		neighborhood.setNeighborhoodId(ControllerUtils.setValue(neighborhood.getNeighborhoodId(), neighborhoodDTO.getNeighborhoodId()));

		neighborhood.setName(ControllerUtils.setValue(neighborhood.getName(), neighborhoodDTO.getName()));



        neighborhood = neighborhoodDao.save(neighborhood);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public NeighborhoodDTO getNeighborhoodDTOById(Integer neighborhoodId) {
	
		Neighborhood neighborhood = neighborhoodDao.getById(neighborhoodId);
			
		
		NeighborhoodConvertCriteriaDTO convertCriteria = new NeighborhoodConvertCriteriaDTO();
		return(this.convertNeighborhoodToNeighborhoodDTO(neighborhood,convertCriteria));
	}







}

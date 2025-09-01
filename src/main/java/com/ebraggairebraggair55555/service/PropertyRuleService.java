package com.ebraggairebraggair55555.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggairebraggair55555.domain.PropertyRule;
import com.ebraggairebraggair55555.dto.PropertyRuleDTO;
import com.ebraggairebraggair55555.dto.PropertyRuleSearchDTO;
import com.ebraggairebraggair55555.dto.PropertyRulePageDTO;
import com.ebraggairebraggair55555.dto.PropertyRuleConvertCriteriaDTO;
import com.ebraggairebraggair55555.service.GenericService;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyRuleService extends GenericService<PropertyRule, Integer> {

	List<PropertyRule> findAll();

	ResultDTO addPropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

    Page<PropertyRule> getAllPropertyRules(Pageable pageable);

    Page<PropertyRule> getAllPropertyRules(Specification<PropertyRule> spec, Pageable pageable);

	ResponseEntity<PropertyRulePageDTO> getPropertyRules(PropertyRuleSearchDTO propertyRuleSearchDTO);
	
	List<PropertyRuleDTO> convertPropertyRulesToPropertyRuleDTOs(List<PropertyRule> propertyRules, PropertyRuleConvertCriteriaDTO convertCriteria);

	PropertyRuleDTO getPropertyRuleDTOById(Integer propertyRuleId);







}






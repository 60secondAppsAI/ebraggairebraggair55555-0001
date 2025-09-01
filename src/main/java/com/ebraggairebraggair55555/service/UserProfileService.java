package com.ebraggairebraggair55555.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggairebraggair55555.domain.UserProfile;
import com.ebraggairebraggair55555.dto.UserProfileDTO;
import com.ebraggairebraggair55555.dto.UserProfileSearchDTO;
import com.ebraggairebraggair55555.dto.UserProfilePageDTO;
import com.ebraggairebraggair55555.dto.UserProfileConvertCriteriaDTO;
import com.ebraggairebraggair55555.service.GenericService;
import com.ebraggairebraggair55555.dto.common.RequestDTO;
import com.ebraggairebraggair55555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserProfileService extends GenericService<UserProfile, Integer> {

	List<UserProfile> findAll();

	ResultDTO addUserProfile(UserProfileDTO userProfileDTO, RequestDTO requestDTO);

	ResultDTO updateUserProfile(UserProfileDTO userProfileDTO, RequestDTO requestDTO);

    Page<UserProfile> getAllUserProfiles(Pageable pageable);

    Page<UserProfile> getAllUserProfiles(Specification<UserProfile> spec, Pageable pageable);

	ResponseEntity<UserProfilePageDTO> getUserProfiles(UserProfileSearchDTO userProfileSearchDTO);
	
	List<UserProfileDTO> convertUserProfilesToUserProfileDTOs(List<UserProfile> userProfiles, UserProfileConvertCriteriaDTO convertCriteria);

	UserProfileDTO getUserProfileDTOById(Integer userProfileId);







}






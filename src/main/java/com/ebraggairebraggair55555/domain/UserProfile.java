package com.ebraggairebraggair55555.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="user_profiles")
@Getter @Setter @NoArgsConstructor
public class UserProfile {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="user_profile_id")
	private Integer userProfileId;
    
  	@Column(name="biography")
	private String biography;
    
  	@Column(name="profile_picture_url")
	private String profilePictureUrl;
    
	




}

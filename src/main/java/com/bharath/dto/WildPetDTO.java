package com.bharath.dto;

import com.bharath.enums.Gender;
import com.bharath.enums.PetType;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class WildPetDTO extends PetDTO{
	
	public WildPetDTO(int id, String name, Gender gender, PetType type, OwnerDTO ownerDTO, String birthPlace) {
		super(id, name, gender, type, ownerDTO);
		this.birthPlace = birthPlace;
	}
	
	private String birthPlace;

	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}
	@Override
	public String toString() {
	    return "WildPetDTO [" +
	            super.toString() +
	            ", birthPlace=" + birthPlace +
	            "]";
	}

	public WildPetDTO() {
		
	}
}

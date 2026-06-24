package com.bharath.dto;

import java.time.LocalDate;

import com.bharath.enums.Gender;
import com.bharath.enums.PetType;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class DomesticPetDTO extends PetDTO {
	public DomesticPetDTO(int id, String name,Gender gender,PetType type,OwnerDTO ownerDTO, LocalDate dateOfBirth) {
		super(id,name,gender,type,ownerDTO);
		this.dateOfBirth = dateOfBirth;
	}
	private LocalDate dateOfBirth;

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	@Override
	public String toString() {
	    return "DomesticPetDTO [" +
	            super.toString() +
	            ", dateOfBirth=" + dateOfBirth +
	            "]";
	}

	public DomesticPetDTO() {
		
	}
	
}

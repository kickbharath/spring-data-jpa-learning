package com.bharath.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.bharath.dto.DomesticPetDTO;
import com.bharath.dto.PetDTO;
import com.bharath.dto.WildPetDTO;
import com.bharath.entity.DomesticPet;
import com.bharath.entity.Pet;
import com.bharath.entity.WildPet;


@Mapper (componentModel = MappingConstants.ComponentModel.SPRING)
public interface PetMapper 
{

	String UNSUPPORTED_PET_INSTANCE = "Unsupported pet instance: %s";
	
	default PetDTO petToPetDTO(Pet pet) 
	{
		// handle nulls gracefully
		if (pet == null) {
			return null;
		}

		if (pet instanceof DomesticPet) {
			return domesticPetToDomesticPetDTO((DomesticPet) pet);
		} 
		else if (pet instanceof WildPet) {
			return wildPetToWildPetDTO((WildPet) pet);
		}
		else 
			throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass().getName()));
	}
	
	@Mapping(target="ownerDTO.petDTO",ignore = true)
	@Mapping(source =  "pet.owner",target = "ownerDTO")
	DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet pet);
	
	@Mapping(target="ownerDTO.petDTO",ignore = true)
	@Mapping(source = "pet.owner",target="ownerDTO")
	WildPetDTO wildPetToWildPetDTO(WildPet pet);
}

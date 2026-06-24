package com.bharath.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.bharath.dto.DomesticPetDTO;
import com.bharath.dto.OwnerDTO;
import com.bharath.dto.PetDTO;
import com.bharath.dto.WildPetDTO;
import com.bharath.entity.DomesticPet;
import com.bharath.entity.Owner;
import com.bharath.entity.Pet;
import com.bharath.entity.WildPet;

@Mapper(componentModel =  MappingConstants.ComponentModel.SPRING)
public interface OwnerMapper {
	
	@Mapping(source="ownerDTO.petDTO",target="pet")
	Owner ownerDTOToOwner(OwnerDTO ownerDTO);
		
	default Pet petDTOToPet(PetDTO petDTO)
	{

		// handle nulls gracefully: MapStruct may call this with a null petDTO
		if (petDTO == null) {
			return null;
		}
		if(petDTO instanceof DomesticPetDTO)
		{		
			return domesticPetDTOToDomesticPet((DomesticPetDTO)petDTO);
		}
		else if(petDTO instanceof WildPetDTO)
		{
			return wildPetDTOToWildPet((WildPetDTO)petDTO);
		}
	    throw new IllegalArgumentException("Unsupported PetDTO type");
	}
	
	@Mapping(source="domesticPetDTO.ownerDTO",target="owner")
	DomesticPet domesticPetDTOToDomesticPet(DomesticPetDTO domesticPetDTO);
	
	@Mapping(source="wildPetDTO.ownerDTO",target="owner")
	WildPet  wildPetDTOToWildPet(WildPetDTO wildPetDTO);
	
	
	@Mapping(source="owner.pet",target="petDTO")
	OwnerDTO ownertoOwnerDTO(Owner owner);
	
	default PetDTO petToPetDTO(Pet pet)
	{
		// handle nulls gracefully: MapStruct may call this with a null pet
		if (pet == null) {
			return null;
		}
		if(pet instanceof DomesticPet)
		{
			return domesticPetToDomesticPetDTO((DomesticPet) pet);
		}
		else if(pet instanceof WildPet)
		{
			return wildPetToWildPetDTO((WildPet)pet);
		}
		else throw new IllegalArgumentException("Unsupported PetDTO type");
	}
	
	@Mapping(target="ownerDTO",ignore=true)
	DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);
	
	@Mapping(target="ownerDTO",ignore=true)
	WildPetDTO wildPetToWildPetDTO(WildPet wildPet);
	
}

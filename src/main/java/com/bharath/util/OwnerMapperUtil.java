package com.bharath.util;

import com.bharath.dto.DomesticPetDTO;
import com.bharath.dto.OwnerDTO;
import com.bharath.dto.PetDTO;
import com.bharath.dto.WildPetDTO;
import com.bharath.entity.DomesticPet;
import com.bharath.entity.Owner;
import com.bharath.entity.Pet;
import com.bharath.entity.WildPet;

//@Deprecated
public class OwnerMapperUtil {

	private static final String UNSUPPORTED_PET_INSTANCE = "Unsupported pet instance: %s";
	public static Owner ownerDTOToOwner(OwnerDTO ownerDTO)
	{
		Owner owner = new Owner();
		owner.setFirstName(ownerDTO.getFirstName());
		owner.setLastName(ownerDTO.getLastName());
		owner.setCity(ownerDTO.getCity());
		owner.setEmailId(ownerDTO.getEmailId());
		owner.setGender(ownerDTO.getGender());
		owner.setMobileNumber(ownerDTO.getMobileNumber());
		owner.setState(ownerDTO.getState());
		Pet pet=petDTOToPet(ownerDTO.getPetDTO());
		owner.setPet(pet);
		return owner;
	}
	
	public static Pet petDTOToPet(PetDTO petDTO)
	{
		
		if(petDTO instanceof DomesticPetDTO)
		{		
			return domesticPetDTOToDomesticPet((DomesticPetDTO) petDTO);
		}
		else if(petDTO instanceof WildPetDTO)
		{
			return wildPetDTOToWildPet((WildPetDTO) petDTO);
		}
	    throw new IllegalArgumentException("Unsupported PetDTO type");
	}
	public static WildPet wildPetDTOToWildPet(PetDTO petDTO) {
		WildPetDTO wildPetDTO=(WildPetDTO) petDTO;
		WildPet pet=new WildPet();
		pet.setName(wildPetDTO.getName());
		pet.setType(wildPetDTO.getType());
		pet.setBirthPlace(wildPetDTO.getBirthPlace());
		pet.setGender(wildPetDTO.getGender());
		return pet;
	}
	public static DomesticPet domesticPetDTOToDomesticPet(PetDTO petDTO) {
		DomesticPetDTO domesticPetDTO=(DomesticPetDTO) petDTO;
		DomesticPet pet=new DomesticPet();
		pet.setName(domesticPetDTO.getName());
		pet.setType(domesticPetDTO.getType());
		pet.setDateOfBirth(domesticPetDTO.getDateOfBirth());
		pet.setGender(domesticPetDTO.getGender());
		return pet;
	}
	
	public static OwnerDTO ownerToOwnerDTO(Owner owner)
	{
		OwnerDTO ownerDTO=new OwnerDTO();
		ownerDTO.setId(owner.getId());
		ownerDTO.setFirstName(owner.getFirstName());
		ownerDTO.setLastName(owner.getLastName());
		ownerDTO.setCity(owner.getCity());
		ownerDTO.setEmailId(owner.getEmailId());
		ownerDTO.setGender(owner.getGender());
		ownerDTO.setMobileNumber(owner.getMobileNumber());
		ownerDTO.setState(owner.getState());
		PetDTO petDTO=petToPetDTOwithoutOwner(owner.getPet());
		ownerDTO.setPetDTO(petDTO);
		return ownerDTO;
//		
//		if(pet instanceof DomesticPet)
//		{
//			ownerDTO.setPetDTO(DomesticPetToDomesticPetDTO((DomesticPet) pet));
//		}
//		else if(pet instanceof WildPet)
//		{
//			ownerDTO.setPetDTO(WildPetToWildPetDTO((WildPet) pet));
//		}
//	    throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass().getSimpleName()));
	}
	
	public static DomesticPetDTO DomesticPetToDomesticPetDTO(DomesticPet domesticPet)
	{
		DomesticPetDTO domesticPetDTO=new DomesticPetDTO();
		domesticPetDTO.setId(domesticPet.getId());
		domesticPetDTO.setName(domesticPet.getName());
		domesticPetDTO.setType(domesticPet.getType());
		domesticPetDTO.setDateOfBirth(domesticPet.getDateOfBirth());
		domesticPetDTO.setGender(domesticPet.getGender());
		return domesticPetDTO;
	}
	
	public static WildPetDTO WildPetToWildPetDTO(WildPet wildPet)
	{
		WildPetDTO wildPetDTO=new WildPetDTO();
		wildPetDTO.setId(wildPet.getId());
		wildPetDTO.setName(wildPet.getName());
		wildPetDTO.setType(wildPet.getType());
		wildPetDTO.setBirthPlace(wildPet.getBirthPlace());	
		wildPetDTO.setGender(wildPet.getGender());
		return wildPetDTO;
	}
	public static PetDTO petToPetDTOwithoutOwner(Pet pet)
	{
		if(pet instanceof DomesticPet)
		{
			return DomesticPetToDomesticPetDTO((DomesticPet) pet);
		}
		else if(pet instanceof WildPet)
		{
			return WildPetToWildPetDTO((WildPet) pet);
		}
	    throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass().getSimpleName()));
	}
	
}

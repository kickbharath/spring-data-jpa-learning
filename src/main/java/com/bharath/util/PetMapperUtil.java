//package com.bharath.util;
//
//import com.bharath.dto.DomesticPetDTO;
//import com.bharath.dto.OwnerDTO;
//import com.bharath.dto.PetDTO;
//import com.bharath.dto.WildPetDTO;
//import com.bharath.entity.DomesticPet;
//import com.bharath.entity.Owner;
//import com.bharath.entity.Pet;
//import com.bharath.entity.WildPet;
////@Deprecated
//public class PetMapperUtil {
//
//	
//	public static PetDTO petToPetDTO(Pet pet) {
//		if (pet instanceof DomesticPet) {
//			return domesticPetToDomesticPetDTO((DomesticPet) pet);
//		} else if (pet instanceof WildPet) {
//			return wildPetToWildPetDTO((WildPet) pet);
//		}
//		throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass().getName()));
//	}
//	
//	private  static WildPetDTO wildPetToWildPetDTO(WildPet pet) {
//		OwnerDTO ownerDTO = ownerToOwnerDTOWithoutPet(pet.getOwner());
//		WildPet wildPet = (WildPet) pet;
//		WildPetDTO petDTO = new WildPetDTO();
//		petDTO.setName(wildPet.getName());
//		petDTO.setType(wildPet.getType());
//		petDTO.setBirthPlace(wildPet.getBirthPlace());
//		petDTO.setGender(wildPet.getGender());
//		petDTO.setOwnerDTO(ownerDTO);
//		return petDTO;
//	}
//	private static DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet pet) {
//		OwnerDTO ownerDTO = ownerToOwnerDTOWithoutPet(pet.getOwner());
//		DomesticPet domesticPet = (DomesticPet) pet;
//		DomesticPetDTO petDTO = new DomesticPetDTO();
//		petDTO.setName(domesticPet.getName());
//		petDTO.setType(domesticPet.getType());
//		petDTO.setDateOfBirth(domesticPet.getDateOfBirth());
//		petDTO.setGender(domesticPet.getGender());
//		petDTO.setOwnerDTO(ownerDTO);
//		return petDTO;
//	}
//	private static OwnerDTO ownerToOwnerDTOWithoutPet(Owner owner) {
//		OwnerDTO ownerDTO = new OwnerDTO();
//		ownerDTO.setId(owner.getId());
//		ownerDTO.setFirstName(owner.getFirstName());
//		ownerDTO.setLastName(owner.getLastName());
//		ownerDTO.setCity(owner.getCity());
//		ownerDTO.setEmailId(owner.getEmailId());
//		ownerDTO.setGender(owner.getGender());
//		ownerDTO.setMobileNumber(owner.getMobileNumber());
//		ownerDTO.setState(owner.getState());
//		return ownerDTO;
//	}
//	
//}
//

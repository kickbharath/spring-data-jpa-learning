package com.bharath.service;

import java.util.List;

import com.bharath.dto.OwnerDTO;
import com.bharath.exceptions.OwnerNotFindException;

public interface OwnerService {
	void saveOwner(OwnerDTO ownerDTO);

	OwnerDTO findOwner(int ownerId) throws OwnerNotFindException;

	void updatePetDetails(int ownerId, String petName) throws OwnerNotFindException;

	void deleteOwner(int ownerId) throws OwnerNotFindException;

	List<OwnerDTO> findAllOwners();
}

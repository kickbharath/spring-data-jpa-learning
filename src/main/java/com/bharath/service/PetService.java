package com.bharath.service;

import com.bharath.dto.PetDTO;
import com.bharath.exceptions.PetNotFoundException;

public interface PetService {
	PetDTO findPet(int petId) throws PetNotFoundException;
}

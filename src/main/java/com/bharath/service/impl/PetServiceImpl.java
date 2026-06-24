package com.bharath.service.impl;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;

import com.bharath.dto.PetDTO;
import com.bharath.exceptions.PetNotFoundException;
import com.bharath.repository.PetRepository;
import com.bharath.service.PetService;
import com.bharath.util.PetMapper;


@Service
public class PetServiceImpl implements PetService {

	private final PetRepository petRepository;
	private final PetMapper petMapper;
	
	public PetServiceImpl(PetRepository petRepository,PetMapper petMapper) {
		this.petRepository = petRepository;
		this.petMapper=petMapper;
	}

	@Value("${pet.not.found}")
	private String petNotFound;

	@Override
	public PetDTO findPet(int petId) throws PetNotFoundException {
		return petRepository.findById(petId)
				.map(petMapper::petToPetDTO)
				.orElseThrow(() -> new PetNotFoundException(String.format(petNotFound, petId)));
	}
}

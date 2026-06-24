package com.bharath.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.bharath.dto.OwnerDTO;
import com.bharath.entity.Owner;
import com.bharath.exceptions.OwnerNotFindException;
import com.bharath.repository.OwnerRepository;
import com.bharath.service.OwnerService;
import com.bharath.util.OwnerMapper;
//import com.bharath.util.OwnerMapperUtil;


//@RequriedArgsConstructor
@Service
public class OwnerServiceImpl implements OwnerService {
	
	private final OwnerRepository ownerRepository;
	private final OwnerMapper ownerMapper;
	@Value("${owner.not.found}")
	private String ownerNotFound;
	
	public OwnerServiceImpl(OwnerRepository ownerRepository,OwnerMapper ownerMapper)
	{
		this.ownerMapper=ownerMapper;
		this.ownerRepository=ownerRepository;
	}

	@Override
	public void saveOwner(OwnerDTO ownerDTO) {
		Owner owner = ownerMapper.ownerDTOToOwner(ownerDTO);
		ownerRepository.save(owner);
	}

	@Override
	public OwnerDTO findOwner(int ownerId) throws OwnerNotFindException {

		return ownerRepository.findById(ownerId)
				.map(ownerMapper::ownertoOwnerDTO)
				.orElseThrow(() -> new OwnerNotFindException(String.format(ownerNotFound, ownerId)));
	}

	@Override
	public void updatePetDetails(int ownerId, String petName) throws OwnerNotFindException {
		Optional<Owner> optionalOwner = ownerRepository.findById(ownerId);
		if (optionalOwner.isEmpty()) {
			throw new OwnerNotFindException(String.format(ownerNotFound, ownerId));
		} else {
			Owner owner=optionalOwner.get();
			owner.getPet().setName(petName);
			ownerRepository.save(owner);
		}
	}

	@Override
	public void deleteOwner(int ownerId) throws OwnerNotFindException {
		Optional<Owner> optionalOwner = ownerRepository.findById(ownerId);
		if (optionalOwner.isEmpty()) {
			throw new OwnerNotFindException(String.format(ownerNotFound, ownerId));
		} else {
			ownerRepository.deleteById(ownerId);
		}
	}

	@Override
	public List<OwnerDTO> findAllOwners() {
		return ownerRepository.findAll()
				.stream()
				.map(ownerMapper::ownertoOwnerDTO)
				.toList();
	}

}

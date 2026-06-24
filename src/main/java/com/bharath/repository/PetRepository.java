package com.bharath.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.bharath.entity.Pet;

public interface PetRepository extends JpaRepository<Pet,Integer>{

}

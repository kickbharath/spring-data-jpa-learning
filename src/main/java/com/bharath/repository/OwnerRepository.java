package com.bharath.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bharath.entity.Owner;

public interface OwnerRepository extends JpaRepository<Owner,Integer>{

}

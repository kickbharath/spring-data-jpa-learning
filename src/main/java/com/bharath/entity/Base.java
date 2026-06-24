package com.bharath.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

@MappedSuperclass
public abstract class Base {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id;

	public int getId() {
		return id;
	}	
	
}

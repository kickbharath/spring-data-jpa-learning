package com.bharath.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "domestic_pet_table")
public class DomesticPet extends Pet {


	@Column(name = "date_of_birth", nullable = false)
	private LocalDate dateOfBirth;



	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}	


}

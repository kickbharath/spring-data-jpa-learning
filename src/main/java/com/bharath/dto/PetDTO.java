package com.bharath.dto;

import java.util.Objects;

import com.bharath.enums.Gender;
import com.bharath.enums.PetType;

public abstract class PetDTO {
	private int id;
	private String name;
	private Gender gender;
	private PetType type;
	private OwnerDTO ownerDTO;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Gender getGender() {
		return gender;
	}
	public void setGender(Gender gender) {
		this.gender = gender;
	}
	public PetType getType() {
		return type;
	}
	public void setType(PetType type) {
		this.type = type;
	}
	public OwnerDTO getOwnerDTO() {
		return ownerDTO;
	}
	public void setOwnerDTO(OwnerDTO ownerDTO) {
		this.ownerDTO = ownerDTO;
	}
	@Override
	public String toString() {
	    return "PetDTO [id=" + id +
	            ", name=" + name +
	            ", gender=" + gender +
	            ", type=" + type +
	            ", ownerDTO=" + ownerDTO +
	            "]";
	}
	
	public PetDTO(int id, String name, Gender gender, PetType type, OwnerDTO ownerDTO) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.type = type;
		this.ownerDTO = ownerDTO;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PetDTO other = (PetDTO) obj;
		return id == other.id;
	}
	
	public PetDTO() {
		
		// TODO Auto-generated constructor stub
	}
	
}

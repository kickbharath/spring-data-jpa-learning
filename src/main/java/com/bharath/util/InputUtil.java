package com.bharath.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

import com.bharath.dto.DomesticPetDTO;
import com.bharath.dto.OwnerDTO;
import com.bharath.dto.PetDTO;
import com.bharath.dto.WildPetDTO;
import com.bharath.enums.Gender;
import com.bharath.enums.PetType;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class InputUtil {
	
	public static int acceptMenuOption(Scanner sc) {
		System.out.println("1. Add a Owner");
		System.out.println("2. fetch owner details.");
		System.out.println("3. update pet details of owner.");
		System.out.println("4. delete owner details.");
		System.out.println("5. fetch all owners.");
		System.out.println("6. fetch pet details.");
		int menuOption = sc.nextInt();
		if(menuOption==1 || menuOption==2 || menuOption==3 || menuOption==4 || menuOption==5 || menuOption==6) {
			System.out.println("you have selected option "+ menuOption);
			return menuOption;
		}
		else {
			System.out.println("Invalid option entered.");
			return acceptMenuOption(sc);
		}
		
	}
	
	public static boolean wantToContinue(Scanner scanner) {
		System.out.println("Press Y to continue and N to exit.");
		char choice = scanner.next().toUpperCase().charAt(0);
		return 'Y' == choice;
	}
	
	public static OwnerDTO acceptOwnerDetails(Scanner sc) {
		System.out.println("Enter owner first name:");
		String firstName = sc.next();
		System.out.println("Enter owner last name:");
		String lastName = sc.next();
		System.out.println("Enter city of the Owner:");
		String city = sc.next();
		System.out.println("Enter state of the Owner:");
		String state = sc.next();
		System.out.println("Enter mobile number of the Owner:");
		String mobileNumber = sc.next();
		System.out.println("Enter email id of the Owner:");
		String emailId = sc.next();
		System.out.println("Enter pet gender of the Owner:");
		String gender = sc.next();
		try {
			OwnerDTO ownerDTO = new OwnerDTO();
			ownerDTO.setFirstName(firstName);
			ownerDTO.setLastName(lastName);
			ownerDTO.setCity(city);
			ownerDTO.setState(state);
			ownerDTO.setMobileNumber(mobileNumber);
			ownerDTO.setEmailId(emailId);
			ownerDTO.setGender(Gender.valueOf(gender));
			return ownerDTO;
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			return acceptOwnerDetails(sc);
		}
	}
	
	public static PetDTO acceptPetDetails(Scanner sc) {
		String birthPlace=null;
		String dateOfBirth=null;
		System.out.println("Enter pet name:");
		String name = sc.next();
		System.out.println("Enter D for Domestic Pet Or W for Wild Pet:");
		char choice=sc.next().toUpperCase().charAt(0);
		
		if(choice=='D') {
			System.out.println("Enter date of birth of the pet in YYYY-MM-DD format:");
			dateOfBirth = sc.next();
		}
		else if(choice!='W')
		{
			System.out.println("Enter place of birth of the pet:");
			birthPlace = sc.next();
		}
		else return acceptPetDetails(sc);
		
		System.out.println("Enter pet Gender");
		String gender = sc.next();
		System.out.println("Enter pet type:" + Arrays.asList(PetType.values()).toString());
		String type = sc.next();
		
		try {
			
			if(choice == 'W') {
				WildPetDTO petDTO=new WildPetDTO();
				petDTO.setName(name);
				petDTO.setGender(Gender.valueOf(gender));
				petDTO.setType(PetType.valueOf(type));
				petDTO.setBirthPlace(birthPlace);	
				return petDTO;
			}
			else if(choice == 'D')
			{
				DomesticPetDTO petDTO=new DomesticPetDTO();
				petDTO.setName(name);
				petDTO.setGender(Gender.valueOf(gender));
				petDTO.setType(PetType.valueOf(type));
				petDTO.setDateOfBirth(convertToLocalDate(dateOfBirth));
				return petDTO;
			}
			else
			{
				throw new IllegalArgumentException("Unsupported pet choice: " + choice);
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			return acceptPetDetails(sc);
		}
	}
	public static String acceptPetDetailsToUpdate(Scanner scanner) {
		System.out.println("Enter updated name of pet:");
		return scanner.next();
	}
	public static int acceptOwnerIdToOperate(Scanner scanner) {
		System.out.println("Enter id of owner:");
		return scanner.nextInt();
	}
	public static int acceptPetIdToOperate(Scanner scanner) {
		System.out.println("Enter id of pet:");
		return scanner.nextInt();
	}

	private static LocalDate convertToLocalDate(String dateOfBirth) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		return LocalDate.parse(dateOfBirth, format);
	}
}
